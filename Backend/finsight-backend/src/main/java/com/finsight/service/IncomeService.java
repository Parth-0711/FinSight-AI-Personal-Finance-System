package com.finsight.service;

import com.finsight.dto.IncomeRequest;
import com.finsight.entity.Income;
import com.finsight.entity.User;
import com.finsight.repository.IncomeRepository;
import com.finsight.repository.UserRepository;
import com.finsight.util.SecurityUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncomeService {

    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;

    public IncomeService(
            IncomeRepository incomeRepository,
            UserRepository userRepository) {

        this.incomeRepository = incomeRepository;
        this.userRepository = userRepository;
    }

    public Income createIncome(IncomeRequest request) {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Income income = new Income();

        income.setTitle(request.getTitle());
        income.setSource(request.getSource());
        income.setAmount(request.getAmount());
        income.setDate(request.getDate());
        income.setDescription(request.getDescription());
        income.setUser(user);

        return incomeRepository.save(income);
    }

    public List<Income> getMyIncomes() {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return incomeRepository.findByUser(user);
    }

    public Income updateIncome(
            Long incomeId,
            IncomeRequest request) {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Income income = incomeRepository
                .findByIdAndUser(incomeId, user)
                .orElseThrow(() ->
                        new RuntimeException("Income not found"));

        income.setTitle(request.getTitle());
        income.setSource(request.getSource());
        income.setAmount(request.getAmount());
        income.setDate(request.getDate());
        income.setDescription(request.getDescription());

        return incomeRepository.save(income);
    }

    public void deleteIncome(Long incomeId) {

        String email = SecurityUtils.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Income income = incomeRepository
                .findByIdAndUser(incomeId, user)
                .orElseThrow(() ->
                        new RuntimeException("Income not found"));

        incomeRepository.delete(income);
    }
}