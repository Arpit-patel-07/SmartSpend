package com.example.smartSpend.converter;
import com.example.smartSpend.dtos.ExpenseResponse;
import com.example.smartSpend.dtos.IncomeResponse;
import com.example.smartSpend.dtos.RecentTransactionDetails;
import com.example.smartSpend.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;

public class RecentTransactionConverter {

    @Autowired
    private static ProfileService profileService;

    public static RecentTransactionDetails expenseResponseToRecentTransactionDetails(ExpenseResponse expenseResponse){

        return RecentTransactionDetails.builder()
                .id(expenseResponse.getId())
                .profileId(profileService.getCurrentProfile().getId())
                .name(expenseResponse.getName())
                .type("Expense")
                .icon(expenseResponse.getIcon())
                .amount(expenseResponse.getAmount())
                .createdAt(expenseResponse.getCreatedAt())
                .updatedAt(expenseResponse.getCreatedAt())
                .date(expenseResponse.getDate())
                .build();
    }

    public static RecentTransactionDetails incomeResponseToRecentTransactionDetails(IncomeResponse incomeResponse){

        return RecentTransactionDetails.builder()
                .profileId(profileService.getCurrentProfile().getId())
                .id(incomeResponse.getId())
                .name(incomeResponse.getName())
                .type("Income")
                .amount(incomeResponse.getAmount())
                .date(incomeResponse.getDate())
                .createdAt(incomeResponse.getCreatedAt())
                .updatedAt(incomeResponse.getUpdatedAt())
                .icon(incomeResponse.getIcon())
                .build();
    }
}
