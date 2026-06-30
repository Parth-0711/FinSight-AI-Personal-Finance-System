package com.finsight.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "budgets")
@Data
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;

    private Double amount;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"expenses", "incomes", "budgets"})
    private User user;
}