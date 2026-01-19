package com.example.smartSpend.dtos;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseRequest {

    private String name;
    private String icon;
    private BigDecimal amount;
    private Long categoryId;
}
