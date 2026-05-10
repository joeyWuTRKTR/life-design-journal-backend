package com.growthlens.dto.journal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiFeedbackDto {
    private List<String> pros;
    private List<String> cons;
    private Map<String, String> perspectives;
}
