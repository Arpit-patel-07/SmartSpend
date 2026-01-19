package com.example.smartSpend.controller;

import com.example.smartSpend.dtos.FilterRequest;
import com.example.smartSpend.dtos.FilterResponse;
import com.example.smartSpend.entity.Income;
import com.example.smartSpend.service.ExpenseService;
import com.example.smartSpend.service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/filter")
public class FilterController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private IncomeService incomeService;

    @PostMapping("userDefine")
    public List<FilterResponse> UserDefineFilters(@RequestBody FilterRequest filterRequest){

        LocalDate startDate = (filterRequest.getStartDate() != null)?filterRequest.getStartDate():LocalDate.MIN;
        LocalDate endDate = (filterRequest.getEndDate() != null)?filterRequest.getEndDate():LocalDate.now();
        String keyword = (filterRequest.setKeyword() !=null)?filterRequest.getKeyword():filterRequest.getKeyword();
        String sort = (filterRequest.getSort() != "Dece")?"Asce":"Dece";
        List<Income> incomeList=  incomeService.userRequirementFilters();
        List<FilterResponse> result = new ArrayList<>();

        for(Income income : incomeList){

        }
    }
}
