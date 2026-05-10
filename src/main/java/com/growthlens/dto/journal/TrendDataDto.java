package com.growthlens.dto.journal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
public class TrendDataDto {
    private Map<String, Double> sevenDayAverage;
    private Map<String, Double> thirtyDayAverage;
    private List<DailyScoreDto> daily;

    @Data
    @Builder
    @AllArgsConstructor
    public static class DailyScoreDto {
        private LocalDate date;
        private Map<String, Integer> scores;
    }
}
