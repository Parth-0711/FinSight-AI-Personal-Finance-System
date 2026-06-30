package com.finsight.controller;

import com.finsight.dto.BudgetRequest;
import com.finsight.entity.Budget;
import com.finsight.service.BudgetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(
            BudgetService budgetService) {

        this.budgetService = budgetService;
    }

    @PostMapping
    public ResponseEntity<Budget> createBudget(
            @RequestBody BudgetRequest request) {

        return ResponseEntity.ok(
                budgetService.createBudget(request)
        );
    }

    @GetMapping
    public ResponseEntity<List<Budget>> getMyBudgets() {

        return ResponseEntity.ok(
                budgetService.getMyBudgets()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Budget> updateBudget(
            @PathVariable Long id,
            @RequestBody BudgetRequest request) {

        return ResponseEntity.ok(
                budgetService.updateBudget(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBudget(
            @PathVariable Long id) {

        budgetService.deleteBudget(id);

        return ResponseEntity.ok("Budget deleted successfully");
    }
}