package com.example.smartSpend.repository;

import com.example.smartSpend.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

        // select * from expense where profile_id = ? and date between ? and ?
        List<Expense> findByProfileIdAndDateBetween(
                Long profileId,
                LocalDate startDate,
                LocalDate endDate
        );

        // select * from expense
        // where profile_id = ? and name like %keyword% and date between ? and ?
        List<Expense> findByProfileIdAndNameContainingIgnoreCaseAndDateBetween(
                Long profileId,
                String keyword,
                LocalDate startDate,
                LocalDate endDate
        );

        // select * from expense where profile_id = ? order by date desc
        List<Expense> findByProfileIdOrderByDateDesc(Long profileId);

        // select * from expense where profile_id = ? order by date desc limit 5
        List<Expense> findTop5ByProfileIdOrderByDateDesc(Long profileId);

        // select sum(amount) from expense where profile_id = ?
        @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.profile.id = :profileId")
        BigDecimal findTotalExpenseByProfileId(@Param("profileId") Long profileId);
}
