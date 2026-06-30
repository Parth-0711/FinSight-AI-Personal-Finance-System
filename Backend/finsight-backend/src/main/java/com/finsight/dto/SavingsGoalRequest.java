package com.finsight.dto;

import lombok.Data;

@Data
public class SavingsGoalRequest {

    private String goalName;

    private Double targetAmount;
}