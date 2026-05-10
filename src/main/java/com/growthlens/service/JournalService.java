package com.growthlens.service;

import com.growthlens.dto.journal.*;
import com.growthlens.model.DailyJournal;
import com.growthlens.model.User;
import com.growthlens.repository.JournalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JournalService {

    private final JournalRepository journalRepository;
    private final GeminiService geminiService;

    public AnalyzeResponse analyze(User user, AnalyzeRequest request) {
        AiFeedbackDto feedback = geminiService.generateInsights(request.getText(), request.getTags());

        DailyJournal journal = DailyJournal.builder()
                .userId(user.getId())
                .content(request.getText())
                .tags(request.getTags())
                .aiFeedback(feedback)
                .build();

        DailyJournal saved = journalRepository.save(journal);
        return AnalyzeResponse.builder()
                .journalId(saved.getId())
                .feedback(feedback)
                .build();
    }

    public List<JournalEntryDto> getUserJournals(User user) {
        return journalRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public TrendDataDto getTrends(User user) {
        return TrendDataDto.builder()
                .sevenDayAverage(Map.of())
                .thirtyDayAverage(Map.of())
                .daily(List.of())
                .build();
    }

    private JournalEntryDto toDto(DailyJournal j) {
        return JournalEntryDto.builder()
                .id(j.getId())
                .content(j.getContent())
                .tags(j.getTags())
                .aiFeedback(j.getAiFeedback())
                .createdAt(j.getCreatedAt())
                .build();
    }
}
