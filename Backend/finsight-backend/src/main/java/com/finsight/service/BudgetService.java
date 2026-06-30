package com.finsight.service;

import com.finsight.dto.BudgetRequest;
import com.finsight.entity.Budget;
import com.finsight.entity.User;
import com.finsight.repository.BudgetRepository;
import com.finsight.repository.UserRepository;
import com.finsight.util.SecurityUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final UserRepository userRepository;

    public BudgetService(
            BudgetRepository budgetRepository,
            UserRepository userRepository) {

        this.budgetRepository = budgetRepository;
        this.userRepository = userRepository;
    }

    public Budget createBudget(BudgetRequest request) {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Budget budget = new Budget();

        budget.setCategory(request.getCategory());
        budget.setAmount(request.getAmount());
        budget.setUser(user);

        return budgetRepository.save(budget);
    }

    public List<Budget> getMyBudgets() {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return budgetRepository.findByUser(user);
    }

    public Budget updateBudget(
            Long budgetId,
            BudgetRequest request) {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Budget budget = budgetRepository
                .findByIdAndUser(budgetId, user)
                .orElseThrow(() ->
                        new RuntimeException("Budget not found"));

        budget.setCategory(request.getCategory());
        budget.setAmount(request.getAmount());

        return budgetRepository.save(budget);
    }

    public void deleteBudget(Long budgetId) {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Budget budget = budgetRepository
                .findByIdAndUser(budgetId, user)
                .orElseThrow(() ->
                        new RuntimeException("Budget not found"));

        budgetRepository.delete(budget);
    }
}