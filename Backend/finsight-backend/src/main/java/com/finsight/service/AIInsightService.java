package com.finsight.service;

import com.finsight.dto.InsightResponse;
import com.finsight.entity.Expense;
import com.finsight.entity.Income;
import com.finsight.entity.User;
import com.finsight.repository.ExpenseRepository;
import com.finsight.repository.IncomeRepository;
import com.finsight.repository.UserRepository;
import com.finsight.util.SecurityUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AIInsightService {

    private final ExpenseRepository expenseRepository;
    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;

    public AIInsightService(
            ExpenseRepository expenseRepository,
            IncomeRepository incomeRepository,
            UserRepository userRepository) {

        this.expenseRepository = expenseRepository;
        this.incomeRepository = incomeRepository;
        this.userRepository = userRepository;
    }

    public InsightResponse generateInsight() {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        List<Expense> expenses =
                expenseRepository.findByUser(user);

        List<Income> incomes =
                incomeRepository.findByUser(user);

        double totalExpense =
                expenses.stream()
                        .mapToDouble(Expense::getAmount)
                        .sum();

        double totalIncome =
                incomes.stream()
                        .mapToDouble(Income::getAmount)
                        .sum();

        if (totalExpense == 0) {

            return new InsightResponse(
                    "No expenses found. Start tracking your spending."
            );
        }

        Map<String, Double> categoryTotals =
                expenses.stream()
                        .collect(Collectors.groupingBy(
                                Expense::getCategory,
                                Collectors.summingDouble(
                                        Expense::getAmount
                                )
                        ));

        String topCategory =
                categoryTotals.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .get()
                        .getKey();

        double topAmount =
                categoryTotals.get(topCategory);

        double percentage =
                (topAmount / totalExpense) * 100;

        if (percentage > 50) {

            return new InsightResponse(
                    topCategory +
                            " expenses account for " +
                            String.format("%.1f", percentage) +
                            "% of your spending. Consider reducing it."
            );
        }

        double savings =
                totalIncome - totalExpense;

        if (totalIncome > 0 &&
                savings > totalIncome * 0.5) {

            return new InsightResponse(
                    "Excellent savings habit! You are saving more than 50% of your income."
            );
        }

        return new InsightResponse(
                "Your spending pattern looks balanced. Keep tracking your finances regularly."
        );
    }
}