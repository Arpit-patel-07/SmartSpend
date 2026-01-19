package com.example.smartSpend.dtos;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecentTransactionDetails {

    private long id;
    private long profileId;
    private String name;
    private String icon;
    private LocalDate date;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private BigDecimal amount;
    private String type;
}
