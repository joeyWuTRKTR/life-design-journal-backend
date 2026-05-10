package com.growthlens.dto.journal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class JournalEntryDto {
    private Long id;
    private String content;
    private List<String> tags;
    private AiFeedbackDto aiFeedback;
    private LocalDateTime createdAt;
}
