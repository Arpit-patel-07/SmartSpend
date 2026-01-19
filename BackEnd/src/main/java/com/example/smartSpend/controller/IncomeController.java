package com.example.smartSpend.controller;

import com.example.smartSpend.dtos.IncomeRequest;
import com.example.smartSpend.dtos.IncomeResponse;
import com.example.smartSpend.service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Income")
public class IncomeController {

    @Autowired
    private IncomeService incomeService;

    @PostMapping("/create")
    public ResponseEntity<IncomeResponse> creteIncome(@RequestBody IncomeRequest incomeRequest){
       return new ResponseEntity<>(incomeService.createIncome(incomeRequest), HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<IncomeResponse>>  getAllIncome(){
        return new ResponseEntity<>(incomeService.getAllIncomeOfCurrentMonth(),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{incomeId}")
    public String deleteIncome(@PathVariable long incomeId){
        incomeService.deleteIncome(incomeId);
        return "Delete SuccessFully !";
    }
}
