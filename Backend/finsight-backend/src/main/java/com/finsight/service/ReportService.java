package com.finsight.service;

import com.finsight.entity.Expense;
import com.finsight.entity.Income;
import com.finsight.entity.User;
import com.finsight.repository.ExpenseRepository;
import com.finsight.repository.IncomeRepository;
import com.finsight.repository.UserRepository;
import com.finsight.util.SecurityUtils;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReportService {

    private final UserRepository userRepository;
    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;

    public ReportService(
            UserRepository userRepository,
            IncomeRepository incomeRepository,
            ExpenseRepository expenseRepository) {

        this.userRepository = userRepository;
        this.incomeRepository = incomeRepository;
        this.expenseRepository = expenseRepository;
    }

    public byte[] generatePdfReport() {

        try {

            String email =
                    SecurityUtils.getCurrentUserEmail();

            User user =
                    userRepository.findByEmail(email)
                            .orElseThrow();

            List<Income> incomes =
                    incomeRepository.findByUser(user);

            List<Expense> expenses =
                    expenseRepository.findByUser(user);

            double totalIncome =
                    incomes.stream()
                            .mapToDouble(Income::getAmount)
                            .sum();

            double totalExpense =
                    expenses.stream()
                            .mapToDouble(Expense::getAmount)
                            .sum();

            double savings =
                    totalIncome - totalExpense;

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            Document document =
                    new Document();

            PdfWriter.getInstance(
                    document,
                    outputStream
            );

            document.open();

            document.add(
                    new Paragraph("FinSight Financial Report")
            );

            document.add(
                    new Paragraph(" ")
            );

            document.add(
                    new Paragraph("User: " +
                            user.getName())
            );

            document.add(
                    new Paragraph("Email: " +
                            user.getEmail())
            );

            document.add(
                    new Paragraph(" ")
            );

            document.add(
                    new Paragraph("Total Income: ₹" +
                            totalIncome)
            );

            document.add(
                    new Paragraph("Total Expense: ₹" +
                            totalExpense)
            );

            document.add(
                    new Paragraph("Total Savings: ₹" +
                            savings)
            );

            document.close();

            return outputStream.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to generate PDF"
            );
        }
    }
}