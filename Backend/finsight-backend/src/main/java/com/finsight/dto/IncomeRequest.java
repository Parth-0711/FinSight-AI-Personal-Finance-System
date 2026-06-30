package com.finsight.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class IncomeRequest {
    @NotBlank
    private String title;

    private String source;
    @NotNull
    private Double amount;

    private LocalDate date;

    private String description;
}