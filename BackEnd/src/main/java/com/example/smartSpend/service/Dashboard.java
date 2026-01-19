package com.example.smartSpend.service;

import com.example.smartSpend.converter.RecentTransactionConverter;
import com.example.smartSpend.dtos.ExpenseResponse;
import com.example.smartSpend.dtos.IncomeResponse;
import com.example.smartSpend.dtos.RecentTransactionDetails;
import com.example.smartSpend.entity.Profile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.http.RequestEntity.put;

@Service
public class Dashboard {

    @Autowired
    private IncomeService incomeService;

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private ProfileService profileService;

    public Map<String,Object> getDashboardData(){

        Profile profile =  profileService.getCurrentProfile();
        List<ExpenseResponse> listOfTop5Expense = expenseService.getLatest5ExpensesForCurrentUser(profile.getId());
        List<IncomeResponse> listOfTop5Income = incomeService.getLatest5ExpensesForCurrentUser(profile.getId());
        BigDecimal totalExpense = expenseService.getTotalExpenseForCurrentUser(profile.getId());
        BigDecimal totalIncome = incomeService.getTotalExpenseForCurrentUser(profile.getId());

        List<RecentTransactionDetails> recentTransactionDetailsList = new ArrayList<>();

        for(ExpenseResponse expenseResponse : listOfTop5Expense){
            RecentTransactionDetails recentTransactionDetails = RecentTransactionConverter.expenseResponseToRecentTransactionDetails(expenseResponse);
            recentTransactionDetailsList.add(recentTransactionDetails);
        }

        for(IncomeResponse incomeResponse : listOfTop5Income){
            RecentTransactionDetails recentTransactionDetails = RecentTransactionConverter.incomeResponseToRecentTransactionDetails(incomeResponse);
            recentTransactionDetailsList.add(recentTransactionDetails);
        }

        Map<String,Object> result = new HashMap<>();
        result.put("totalBalance",totalIncome.subtract(totalExpense));
        result.put("totalIncome",totalIncome);
        result.put("totalExpense",totalExpense);
        result.put("recentExpense",listOfTop5Expense);
        result.put("recentIncome",listOfTop5Income);
        result.put("recentTransactionDetailsList",recentTransactionDetailsList);

        return  result;
    }
}
