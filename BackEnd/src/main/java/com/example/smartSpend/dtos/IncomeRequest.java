package com.example.smartSpend.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class IncomeRequest {

    private String name;
    private String icon;
    private BigDecimal amount;
    private Long categoryId;
}
