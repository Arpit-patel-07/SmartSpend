package com.example.smartSpend.converter;

import com.example.smartSpend.dtos.IncomeRequest;
import com.example.smartSpend.dtos.IncomeResponse;
import com.example.smartSpend.entity.Income;

public class IncomeConverter {

    public static Income incomeRequestToincome(IncomeRequest incomeRequest){

        return Income.builder()
                .amount(incomeRequest.getAmount())
                .icon(incomeRequest.getIcon())
                .name(incomeRequest.getName())
                .build();
    }

    public static IncomeResponse  incomeToIncomeResponse(Income income){

        return IncomeResponse.builder()
                .id(income.getId())
                .name(income.getName())
                .amount(income.getAmount())
                .updatedAt(income.getUpdatedAt())
                .createdAt(income.getCreatedAt())
                .date(income.getDate())
                .categoryName(income.getCategory().getCategoryName())
                .icon(income.getIcon())
                .build();
    }
}
