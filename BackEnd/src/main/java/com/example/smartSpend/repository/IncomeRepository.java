package com.example.smartSpend.repository;
import com.example.smartSpend.entity.Income;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {


    // select * from income
    // where profile_id = ? and date between ? and ?
    List<Income> findByProfileIdAndDateBetween(
            Long profileId,
            LocalDate startDate,
            LocalDate endDate
    );

    // select * from income
    // where profile_id = ? and name like %keyword% and date between ? and ?
    List<Income> findByProfileIdAndNameContainingIgnoreCaseAndDateBetween(
            Long profileId,
            String keyword,
            LocalDate startDate,
            LocalDate endDate
    );

    // select * from income
    // where profile_id = ? order by date desc
    List<Income> findByProfileIdOrderByDateDesc(Long profileId);

    // select * from income
    // where profile_id = ? order by date desc limit 5
    List<Income> findTop5ByProfileIdOrderByDateDesc(Long profileId);

    // select sum(amount) from income
    // where profile_id = ?
    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Income e WHERE e.profile.id = :profileId")
    BigDecimal findTotalIncomeByProfileId(@Param("profileId") Long profileId);

}
