package com.finsight.controller;

import com.finsight.dto.IncomeRequest;
import com.finsight.entity.Income;
import com.finsight.service.IncomeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incomes")
public class IncomeController {

    private final IncomeService incomeService;

    public IncomeController(
            IncomeService incomeService) {

        this.incomeService = incomeService;
    }

    @PostMapping
    public ResponseEntity<Income> createIncome(
            @RequestBody IncomeRequest request) {

        return ResponseEntity.ok(
                incomeService.createIncome(request)
        );
    }

    @GetMapping
    public ResponseEntity<List<Income>> getMyIncomes() {

        return ResponseEntity.ok(
                incomeService.getMyIncomes()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Income> updateIncome(
            @PathVariable Long id,
            @RequestBody IncomeRequest request) {

        return ResponseEntity.ok(
                incomeService.updateIncome(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIncome(
            @PathVariable Long id) {

        incomeService.deleteIncome(id);

        return ResponseEntity.ok("Income deleted successfully");
    }
}