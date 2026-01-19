package com.example.smartSpend.controller;

import com.example.smartSpend.dtos.ExpenseRequest;
import com.example.smartSpend.dtos.ExpenseResponse;
import com.example.smartSpend.service.ExpenseService;
import com.example.smartSpend.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/create")
    public ResponseEntity<ExpenseResponse> creteExpense(@RequestBody ExpenseRequest expenseRequest){
        return new ResponseEntity<>(expenseService.createExpense(expenseRequest), HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<ExpenseResponse>>  getAllExpense(){
        return new ResponseEntity<>(expenseService.getAllExpenseOfCurrentMonth(),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{expenseId}")
    public String deleteExpense(@PathVariable long expenseId){
        expenseService.deleteExpense(expenseId);
        return "Delete SuccessFully !";
    }
}
