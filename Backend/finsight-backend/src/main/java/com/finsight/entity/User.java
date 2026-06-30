package com.finsight.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    @JsonIgnore
    private String password;

    private String role;


    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Expense> expenses;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Income> incomes;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Budget> budgets;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<SavingsGoal> savingsGoals;
}