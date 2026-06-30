package com.finsight.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BudgetAnalysisResponse {

    private String category;

    private Double budget;

    private Double spent;

    private Double remaining;

    private Double usagePercentage;
}