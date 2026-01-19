package com.example.smartSpend.service;

import com.example.smartSpend.converter.IncomeConverter;
import com.example.smartSpend.dtos.FilterRequest;
import com.example.smartSpend.dtos.IncomeRequest;
import com.example.smartSpend.dtos.IncomeResponse;
import com.example.smartSpend.entity.Category;
import com.example.smartSpend.entity.Expense;
import com.example.smartSpend.entity.Income;
import com.example.smartSpend.entity.Profile;
import com.example.smartSpend.repository.CategoryRepository;
import com.example.smartSpend.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class IncomeService {

    @Autowired
    private IncomeRepository incomeRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProfileService profileService;

    public IncomeResponse createIncome(IncomeRequest incomeRequest){
        Category category = categoryRepository.findById(incomeRequest.getCategoryId()).get();
        Profile profile = profileService.getCurrentProfile();
        Income income = IncomeConverter.incomeRequestToincome(incomeRequest);
        income.setDate(LocalDate.now());
        income.setCategory(category);
        income.setProfile(profile);
        return IncomeConverter.incomeToIncomeResponse(incomeRepository.save(income));
    }

    @Transactional(readOnly = true)
    public List<IncomeResponse> getAllIncomeOfCurrentMonth(){

        Profile profile = profileService.getCurrentProfile();
        LocalDate now = LocalDate.now();
        LocalDate startDate = now.withDayOfMonth(1);
        LocalDate endDate = now.withDayOfMonth(now.lengthOfMonth());
        List<Income> incomeList = incomeRepository.findByProfileIdAndDateBetween(profile.getId(),startDate,endDate);
        List<IncomeResponse> incomeResponseList = new ArrayList<>();

        for(Income income : incomeList){
            IncomeResponse incomeResponse = IncomeConverter.incomeToIncomeResponse(income);
            incomeResponseList.add(incomeResponse);
        }

        return incomeResponseList;
    }

    @Transactional
    public void deleteIncome(long incomeId){
        Optional<Income> income = incomeRepository.findById(incomeId);
        if(income.isEmpty()) throw new RuntimeException("Resource Not Found");
        incomeRepository.delete(income.get());
    }

    public List<IncomeResponse> getLatest5ExpensesForCurrentUser(long profileId){
        List<Income> incomeList = incomeRepository.findTop5ByProfileIdOrderByDateDesc(profileId);
        List<IncomeResponse> incomeResponseList = new ArrayList<>();

        for(Income income : incomeList){
            IncomeResponse incomeResponse = IncomeConverter.incomeToIncomeResponse(income);
            incomeResponseList.add(incomeResponse);
        }
        return incomeResponseList;
    };

    public List<Income> userRequirementFilters(@RequestBody FilterRequest filterRequest){
        Profile profile = profileService.getCurrentProfile();
        return incomeRepository.findByProfileIdAndNameContainingIgnoreCaseAndDateBetween(profile.getId(),filterRequest.getKeyword(),filterRequest.getStartDate(),filterRequest.getEndDate());
    }


    public BigDecimal getTotalExpenseForCurrentUser(long profileId){
        BigDecimal  totalIncome = incomeRepository.findTotalIncomeByProfileId(profileId);
        return (totalIncome != null)? totalIncome : BigDecimal.ZERO;
    }


}
