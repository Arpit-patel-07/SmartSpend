package com.example.smartSpend.dtos;

import com.example.smartSpend.entity.Category;
import com.example.smartSpend.entity.Profile;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IncomeResponse {

    private long id;
    private String name;
    private String icon;
    private LocalDate date;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private BigDecimal amount;
    private String categoryName;
}
