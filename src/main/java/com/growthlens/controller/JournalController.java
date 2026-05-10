package com.growthlens.controller;

import com.growthlens.dto.journal.*;
import com.growthlens.model.User;
import com.growthlens.service.JournalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/journal")
@RequiredArgsConstructor
public class JournalController {

    private final JournalService journalService;

    @PostMapping("/analyze")
    public ResponseEntity<AnalyzeResponse> analyze(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody AnalyzeRequest request
    ) {
        return ResponseEntity.ok(journalService.analyze(user, request));
    }

    @GetMapping
    public ResponseEntity<List<JournalEntryDto>> getJournals(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(journalService.getUserJournals(user));
    }

    @GetMapping("/trends")
    public ResponseEntity<TrendDataDto> getTrends(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(journalService.getTrends(user));
    }
}
