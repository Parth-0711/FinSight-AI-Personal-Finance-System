package com.finsight.repository;

import com.finsight.entity.Income;
import com.finsight.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface IncomeRepository extends JpaRepository<Income, Long> {

    List<Income> findByUser(User user);

    Optional<Income> findByIdAndUser(Long id, User user);

    @Query("""
       SELECT COALESCE(SUM(i.amount),0)
       FROM Income i
       WHERE i.user = :user
       """)
    Double getTotalIncomeByUser(User user);
}