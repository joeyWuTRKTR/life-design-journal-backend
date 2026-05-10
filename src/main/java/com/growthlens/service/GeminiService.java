package com.growthlens.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.growthlens.dto.journal.AiFeedbackDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GeminiService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model:gemini-2.0-flash}")
    private String model;

    public AiFeedbackDto generateInsights(String text, java.util.List<String> tags) {
        String tagsStr = String.join(", ", tags);

        String prompt = """
                You are a compassionate life mentor. Analyze this journal entry considering the user's tagged areas.

                Journal:
                %s

                Tagged areas: %s

                Return ONLY a valid JSON object with this exact structure (no markdown, no extra text):
                {
                  "pros": ["positive observation 1", "positive observation 2", "positive observation 3"],
                  "cons": ["concern or risk 1", "concern or risk 2"],
                  "perspectives": {
                    "psychologist": "2-3 sentence insight on emotional patterns and mental well-being.",
                    "teacher": "2-3 sentence insight on growth, learning, and skill development.",
                    "parent": "2-3 sentence insight on balance, self-care, and long-term security."
                  }
                }

                Be specific, practical, and empathetic. Focus on reducing mental friction.
                """.formatted(text, tagsStr);

        String raw = callGemini(prompt);
        try {
            return objectMapper.readValue(raw, AiFeedbackDto.class);
        } catch (JsonProcessingException e) {
            return AiFeedbackDto.builder()
                    .pros(List.of("You took time to reflect today — that itself is a win."))
                    .cons(List.of("Insight generation encountered an issue. Try again."))
                    .perspectives(Map.of(
                            "psychologist", "Consistent journaling builds emotional self-awareness.",
                            "teacher", "Reflection is the first step toward deliberate growth.",
                            "parent", "Be patient and kind with yourself on difficult days."
                    ))
                    .build();
        }
    }

    private String callGemini(String prompt) {
        String url = "https://generativelanguage.googleapis.com/v1beta/models/"
                + model + ":generateContent";

        Map<String, Object> body = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(Map.of("text", prompt)))
                )
        );

        try {
            String responseStr = webClient.post()
                    .uri(url)
                    .header("X-goog-api-key", apiKey)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JsonNode root = objectMapper.readTree(responseStr);
            return root.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();
        } catch (WebClientResponseException e) {
            System.err.println("Gemini API error (" + e.getStatusCode() + "): " + e.getResponseBodyAsString());
            return "{}";
        } catch (Exception e) {
            System.err.println("Gemini API error: " + e.getMessage());
            e.printStackTrace();
            return "{}";
        }
    }
}
