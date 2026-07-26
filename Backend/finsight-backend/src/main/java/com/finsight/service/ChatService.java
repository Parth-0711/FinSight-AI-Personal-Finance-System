package com.finsight.service;

import com.finsight.dto.ChatResponse;
import com.finsight.dto.DashboardResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final DashboardService dashboardService;

    public ChatService(
            DashboardService dashboardService) {

        this.dashboardService = dashboardService;
    }

    public ChatResponse getReply(String message) {

        DashboardResponse summary =
                dashboardService.getDashboardSummary();

        String userMessage =
                message.toLowerCase();

        if (userMessage.contains("hello")) {

            return new ChatResponse(
                    "Hello! I am your FinSight AI Assistant."
            );
        }

        if (userMessage.contains("expense")) {

            return new ChatResponse(
                    "Your total expense is ₹" +
                            summary.getTotalExpense() +
                            ". Consider reviewing your spending if expenses are growing faster than income."
            );
        }

        if (userMessage.contains("income")) {

            return new ChatResponse(
                    "Your total income is ₹" +
                            summary.getTotalIncome()
            );
        }

        if (userMessage.contains("saving")) {

            if(summary.getTotalSavings() > 10000) {

                return new ChatResponse(
                        "Great job! Your savings are ₹"
                                + summary.getTotalSavings()
                                + ". You are maintaining healthy financial discipline."
                );
            }

            return new ChatResponse(
                    "Your savings are ₹"
                            + summary.getTotalSavings()
                            + ". Consider increasing monthly savings."
            );
        }

        if (userMessage.contains("health")) {

            int score =
                    summary.getTotalIncome() > 0
                            ? (int) (
                            (summary.getTotalSavings() * 100)
                                    / summary.getTotalIncome()
                    )
                            : 0;

            String status;

            if (score >= 50) {
                status = "Excellent financial health.";
            } else if (score >= 30) {
                status = "Good financial health.";
            } else {
                status = "Needs improvement. Try reducing expenses and increasing savings.";
            }

            return new ChatResponse(
                    "Your financial health score is "
                            + score
                            + "%.\nStatus: "
                            + status
            );
        }

        return new ChatResponse(
                "Sorry, I don't understand that question yet."
        );
    }
}