package com.finsight.repository;

import com.finsight.entity.Expense;
import com.finsight.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import com.finsight.dto.CategoryExpenseResponse;



import java.util.List;

public interface ExpenseRepository
        extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);
    Optional<Expense> findByIdAndUser(Long id, User user);
    @Query("""
       SELECT COALESCE(SUM(e.amount),0)
       FROM Expense e
       WHERE e.user = :user
       """)
    Double getTotalExpenseByUser(User user);
    @Query("""
    SELECT new com.finsight.dto.CategoryExpenseResponse(
        e.category,
        SUM(e.amount)
        )
        FROM Expense e
WHERE e.user = :user
GROUP BY e.category
""")

    List<CategoryExpenseResponse> getExpensesByCategory(User user);
    @Query("""
SELECT COALESCE(SUM(e.amount),0)
FROM Expense e
WHERE e.user = :user
AND e.category = :category
""")
    Double getTotalSpentByCategory(User user, String category);

}