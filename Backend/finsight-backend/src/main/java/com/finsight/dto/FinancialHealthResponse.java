package com.finsight.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FinancialHealthResponse {

    private Double totalIncome;
    private Double totalExpense;
    private Double savings;
    private Double savingsRate;
    private Integer score;
    private String status;
}