package com.example.smartSpend.converter;

import com.example.smartSpend.dtos.CategoryRequest;
import com.example.smartSpend.dtos.CategoryResponse;
import com.example.smartSpend.dtos.ExpenseRequest;
import com.example.smartSpend.entity.Expense;
import com.example.smartSpend.dtos.ExpenseResponse;
import com.example.smartSpend.entity.Category;
import com.example.smartSpend.entity.Expense;

public class ExpenseConverter {
    public static Expense expenseRequestToexpense(ExpenseRequest expenseRequest){

        return Expense.builder()
                .amount(expenseRequest.getAmount())
                .icon(expenseRequest.getIcon())
                .name(expenseRequest.getName())
                .build();
    }

    public static ExpenseResponse expenseToExpenseResponse(Expense expense){

        return ExpenseResponse.builder()
                .id(expense.getId())
                .name(expense.getName())
                .amount(expense.getAmount())
                .updatedAt(expense.getUpdatedAt())
                .createdAt(expense.getCreatedAt())
                .date(expense.getDate())
                .categoryName(expense.getCategory().getCategoryName())
                .icon(expense.getIcon())
                .build();
    }
}
