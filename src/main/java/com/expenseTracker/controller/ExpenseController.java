package com.expenseTracker.controller;

import com.expenseTracker.dto.APIResponse;
import com.expenseTracker.dto.ExpenseRequest;
import com.expenseTracker.model.Expense;
import com.expenseTracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenseTracker")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @GetMapping("/getAllExpenses")
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    @PostMapping("/addExpense")
    public ResponseEntity<APIResponse> addExpense(@RequestBody ExpenseRequest expenseRequest) {
        System.out.println(expenseRequest);
        return expenseService.addExpense(expenseRequest);
    }

    @DeleteMapping("/deleteExpense/{id}")
    public ResponseEntity<APIResponse> deleteExpense(@PathVariable long id) {
        return expenseService.deleteExpense(id);
    }

    @PutMapping("/updateExpense/{id}")
    public ResponseEntity<APIResponse> updateExpense(@PathVariable long id,
                                                     @RequestBody ExpenseRequest expenseRequest) {
        return expenseService.updateExpense(id,expenseRequest);
    }
}
