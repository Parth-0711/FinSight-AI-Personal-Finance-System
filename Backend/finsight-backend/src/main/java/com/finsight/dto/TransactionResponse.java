package com.finsight.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class TransactionResponse {

    private String type;
    private String title;
    private Double amount;
    private LocalDate date;
}