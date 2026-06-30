package com.finsight.controller;

import com.finsight.dto.SavingsGoalRequest;
import com.finsight.entity.SavingsGoal;
import com.finsight.service.SavingsGoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class SavingsGoalController {

    private final SavingsGoalService savingsGoalService;

    public SavingsGoalController(
            SavingsGoalService savingsGoalService) {

        this.savingsGoalService = savingsGoalService;
    }

    @PostMapping
    public ResponseEntity<SavingsGoal> createGoal(
            @RequestBody SavingsGoalRequest request) {

        return ResponseEntity.ok(
                savingsGoalService.createGoal(request)
        );
    }

    @GetMapping
    public ResponseEntity<List<SavingsGoal>> getGoals() {

        return ResponseEntity.ok(
                savingsGoalService.getMyGoals()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SavingsGoal> updateGoal(
            @PathVariable Long id,
            @RequestBody SavingsGoalRequest request) {

        return ResponseEntity.ok(
                savingsGoalService.updateGoal(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGoal(
            @PathVariable Long id) {

        savingsGoalService.deleteGoal(id);

        return ResponseEntity.ok(
                "Goal deleted successfully"
        );
    }
}