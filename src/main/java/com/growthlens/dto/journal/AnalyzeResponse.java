package com.growthlens.dto.journal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class AnalyzeResponse {
    private Long journalId;
    private AiFeedbackDto feedback;
}
