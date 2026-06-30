package com.finsight.service;

import com.finsight.dto.SavingsGoalRequest;
import com.finsight.entity.SavingsGoal;
import com.finsight.entity.User;
import com.finsight.repository.SavingsGoalRepository;
import com.finsight.repository.UserRepository;
import com.finsight.util.SecurityUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavingsGoalService {

    private final SavingsGoalRepository savingsGoalRepository;
    private final UserRepository userRepository;

    public SavingsGoalService(
            SavingsGoalRepository savingsGoalRepository,
            UserRepository userRepository) {

        this.savingsGoalRepository = savingsGoalRepository;
        this.userRepository = userRepository;
    }

    public SavingsGoal createGoal(
            SavingsGoalRequest request) {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        SavingsGoal goal = new SavingsGoal();

        goal.setGoalName(
                request.getGoalName());

        goal.setTargetAmount(
                request.getTargetAmount());

        goal.setUser(user);

        return savingsGoalRepository.save(goal);
    }

    public List<SavingsGoal> getMyGoals() {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        return savingsGoalRepository.findByUser(user);
    }

    public SavingsGoal updateGoal(
            Long id,
            SavingsGoalRequest request) {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        SavingsGoal goal =
                savingsGoalRepository
                        .findByIdAndUser(id, user)
                        .orElseThrow();

        goal.setGoalName(
                request.getGoalName());

        goal.setTargetAmount(
                request.getTargetAmount());

        return savingsGoalRepository.save(goal);
    }

    public void deleteGoal(Long id) {

        String email =
                SecurityUtils.getCurrentUserEmail();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow();

        SavingsGoal goal =
                savingsGoalRepository
                        .findByIdAndUser(id, user)
                        .orElseThrow();

        savingsGoalRepository.delete(goal);
    }
}