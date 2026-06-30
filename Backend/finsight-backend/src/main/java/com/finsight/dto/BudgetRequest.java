package com.finsight.dto;

import lombok.Data;

@Data
public class BudgetRequest {

    private String category;

    private Double amount;
}