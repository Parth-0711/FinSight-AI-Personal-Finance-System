package com.finsight.controller;

import com.finsight.dto.InsightResponse;
import com.finsight.service.AIInsightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AIInsightController {

    private final AIInsightService aiInsightService;

    public AIInsightController(
            AIInsightService aiInsightService) {

        this.aiInsightService = aiInsightService;
    }

    @GetMapping("/insights")
    public ResponseEntity<InsightResponse>
    getInsight() {

        return ResponseEntity.ok(
                aiInsightService.generateInsight()
        );
    }
}