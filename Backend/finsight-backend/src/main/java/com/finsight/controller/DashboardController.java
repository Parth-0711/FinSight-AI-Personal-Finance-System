package com.finsight.controller;

import com.finsight.dto.DashboardResponse;
import com.finsight.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.finsight.dto.CategoryExpenseResponse;
import java.util.List;
import com.finsight.dto.BudgetAnalysisResponse;
import com.finsight.dto.TransactionResponse;
import com.finsight.dto.FinancialHealthResponse;


@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(
            DashboardService dashboardService) {

        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public ResponseEntity<DashboardResponse> getSummary() {

        return ResponseEntity.ok(
                dashboardService.getDashboardSummary()
        );
    }

    @GetMapping("/expenses-by-category")
    public ResponseEntity<List<CategoryExpenseResponse>>
    getCategoryWiseExpenses() {

        return ResponseEntity.ok(
                dashboardService.getCategoryWiseExpenses()
        );
    }

    @GetMapping("/budget-analysis")
    public ResponseEntity<List<BudgetAnalysisResponse>>
    getBudgetAnalysis() {

        return ResponseEntity.ok(
                dashboardService.getBudgetAnalysis()
        );
    }

    @GetMapping("/recent-transactions")
    public ResponseEntity<List<TransactionResponse>>
    getRecentTransactions() {

        return ResponseEntity.ok(
                dashboardService.getRecentTransactions()
        );
    }

    @GetMapping("/financial-health")
    public ResponseEntity<FinancialHealthResponse>
    getFinancialHealth() {

        return ResponseEntity.ok(
                dashboardService.getFinancialHealth()
        );
    }
}