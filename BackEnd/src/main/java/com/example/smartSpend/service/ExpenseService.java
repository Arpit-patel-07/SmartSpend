package com.example.smartSpend.service;

import com.example.smartSpend.converter.ExpenseConverter;
import com.example.smartSpend.dtos.ExpenseRequest;
import com.example.smartSpend.dtos.ExpenseResponse;
import com.example.smartSpend.dtos.FilterRequest;
import com.example.smartSpend.dtos.filterRequest;
import com.example.smartSpend.entity.*;
import com.example.smartSpend.entity.Expense;
import com.example.smartSpend.repository.CategoryRepository;
import com.example.smartSpend.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProfileService profileService;

    public ExpenseResponse createExpense(ExpenseRequest expenseRequest){
        Category category = categoryRepository.findById(expenseRequest.getCategoryId()).get();
        Profile profile = profileService.getCurrentProfile();
        Expense expense = ExpenseConverter.expenseRequestToexpense(expenseRequest);
        expense.setDate(LocalDate.now());
        expense.setCategory(category);
        expense.setProfile(profile);
        return ExpenseConverter.expenseToExpenseResponse(expense);
    }

    public List<Expense> userRequirementFilters(@RequestBody FilterRequest filterRequest){
        Profile profile = profileService.getCurrentProfile();
        return expenseRepository.findByProfileIdAndNameContainingIgnoreCaseAndDateBetween(profile.getId(),filterRequest.getKeyword(),filterRequest.getStartDate(),filterRequest.getEndDate());
    }


    @Transactional(readOnly = true)
    public List<ExpenseResponse> getAllExpenseOfCurrentMonth(){

        Profile profile = profileService.getCurrentProfile();
        LocalDate now = LocalDate.now();
        LocalDate startDate = now.withDayOfMonth(1);
        LocalDate endDate = now.withDayOfMonth(now.lengthOfMonth());
        List<Expense> expenseList = expenseRepository.findByProfileIdAndDateBetween(profile.getId(),startDate,endDate);
        List<ExpenseResponse> expenseResponseList = new ArrayList<>();

        for(Expense expense : expenseList){
            ExpenseResponse expenseResponse = ExpenseConverter.expenseToExpenseResponse(expense);
            expenseResponseList.add(expenseResponse);
        }

        return expenseResponseList;
    }

    @Transactional
    public void deleteExpense(long expenseId){
        Optional<Expense> expense = expenseRepository.findById(expenseId);
        if(expense.isEmpty()) throw new RuntimeException("Resource Not Found");
        expenseRepository.delete(expense.get());
    }

    public List<ExpenseResponse> getLatest5ExpensesForCurrentUser(long profileId){
        List<Expense> expenseList = expenseRepository.findTop5ByProfileIdOrderByDateDesc(profileId);
        List<ExpenseResponse> expenseResponseList = new ArrayList<>();

        for(Expense expense : expenseList){
            ExpenseResponse expenseResponse = ExpenseConverter.expenseToExpenseResponse(expense);
            expenseResponseList.add(expenseResponse);
        }
        return expenseResponseList;
    };

    public BigDecimal getTotalExpenseForCurrentUser(long profileId){
        BigDecimal  totalExpense = expenseRepository.findTotalExpenseByProfileId(profileId);
        return (totalExpense != null)? totalExpense : BigDecimal.ZERO;
    }
}
