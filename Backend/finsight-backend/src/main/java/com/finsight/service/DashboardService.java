package com.finsight.service;

import com.finsight.dto.DashboardResponse;
import com.finsight.entity.User;
import com.finsight.repository.ExpenseRepository;
import com.finsight.repository.IncomeRepository;
import com.finsight.repository.UserRepository;
import com.finsight.util.SecurityUtils;
import org.springframework.stereotype.Service;
import com.finsight.dto.CategoryExpenseResponse;
import java.util.List;
import com.finsight.dto.BudgetAnalysisResponse;
import com.finsight.entity.Budget;
import com.finsight.repository.BudgetRepository;
import com.finsight.dto.TransactionResponse;
import com.finsight.entity.Expense;
import com.finsight.entity.Income;
import com.finsight.dto.FinancialHealthResponse;


import java.util.ArrayList;
import java.util.Comparator;

import java.util.ArrayList;

@Service
public class DashboardService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final BudgetRepository budgetRepository;

    public DashboardService(
            IncomeRepository incomeRepository,
            ExpenseRepository expenseRepository,
            UserRepository userRepository,
            BudgetRepository budgetRepository) {

        this.incomeRepository = incomeRepository;
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.budgetRepository = budgetRepository;
    }

    public DashboardResponse getDashboardSummary() {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        Double totalIncome =
                incomeRepository.getTotalIncomeByUser(user);

        Double totalExpense =
                expenseRepository.getTotalExpenseByUser(user);

        Double savings =
                totalIncome - totalExpense;

        return new DashboardResponse(
                totalIncome,
                totalExpense,
                savings
        );
    }

    public List<CategoryExpenseResponse>
    getCategoryWiseExpenses() {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        return expenseRepository
                .getExpensesByCategory(user);
    }

    public List<BudgetAnalysisResponse>
    getBudgetAnalysis() {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        List<Budget> budgets =
                budgetRepository.findByUser(user);

        List<BudgetAnalysisResponse> result =
                new ArrayList<>();

        for (Budget budget : budgets) {

            Double spent =
                    expenseRepository
                            .getTotalSpentByCategory(
                                    user,
                                    budget.getCategory()
                            );

            Double remaining =
                    budget.getAmount() - spent;

            Double percentage =
                    (spent / budget.getAmount()) * 100;

            result.add(
                    new BudgetAnalysisResponse(
                            budget.getCategory(),
                            budget.getAmount(),
                            spent,
                            remaining,
                            percentage
                    )
            );
        }

        return result;
    }

    public List<TransactionResponse>
    getRecentTransactions() {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        List<TransactionResponse> transactions =
                new ArrayList<>();

        List<Expense> expenses =
                expenseRepository.findByUser(user);

        for (Expense expense : expenses) {

            transactions.add(
                    new TransactionResponse(
                            "EXPENSE",
                            expense.getTitle(),
                            expense.getAmount(),
                            expense.getDate()
                    )
            );
        }

        List<Income> incomes =
                incomeRepository.findByUser(user);

        for (Income income : incomes) {

            transactions.add(
                    new TransactionResponse(
                            "INCOME",
                            income.getSource(),
                            income.getAmount(),
                            income.getDate()
                    )
            );
        }

        transactions.sort(
                Comparator.comparing(
                        TransactionResponse::getDate
                ).reversed()
        );

        return transactions;
    }

    public FinancialHealthResponse
    getFinancialHealth() {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        double totalIncome =
                incomeRepository.findByUser(user)
                        .stream()
                        .mapToDouble(Income::getAmount)
                        .sum();

        double totalExpense =
                expenseRepository.findByUser(user)
                        .stream()
                        .mapToDouble(Expense::getAmount)
                        .sum();

        double savings =
                totalIncome - totalExpense;

        double savingsRate = 0;

        if (totalIncome > 0) {

            savingsRate =
                    (savings / totalIncome) * 100;
        }

        int score =
                (int) Math.max(
                        0,
                        Math.min(100, savingsRate)
                );

        String status;

        if (score >= 80) {

            status = "Excellent";
        } else if (score >= 60) {

            status = "Good";
        } else if (score >= 40) {

            status = "Average";
        } else {

            status = "Poor";
        }

        return new FinancialHealthResponse(
                totalIncome,
                totalExpense,
                savings,
                savingsRate,
                score,
                status
        );
    }
}