package com.growthlens.dto.journal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class AnalyzeRequest {
    @NotBlank
    private String text;

    @NotNull
    private List<String> tags;
}
