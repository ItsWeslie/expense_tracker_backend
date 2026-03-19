package com.expenseTracker.service;

import com.expenseTracker.dto.APIResponse;
import com.expenseTracker.dto.ExpenseRequest;
import com.expenseTracker.exception.ExpenseNotFoundException;
import com.expenseTracker.exception.InvalidExpenseException;
import com.expenseTracker.exception.InvalidIncomeException;
import com.expenseTracker.mappers.ExpenseMapper;
import com.expenseTracker.model.Expense;
import com.expenseTracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;

    @Transactional(rollbackFor = {InvalidIncomeException.class, InvalidExpenseException.class})
    public ResponseEntity<APIResponse> addExpense(ExpenseRequest expenseRequest) {

        isIncomeValid(expenseRequest.getIncome());
        isExpenseValid(expenseRequest.getExpense());

        Expense expense = expenseMapper.apply(expenseRequest);

        expenseRepository.save(expense);

        return ResponseEntity.ok(new APIResponse("Successfully added expense"));
    }

    public ResponseEntity<List<Expense>> getAllExpenses() {

        List<Expense> expenses = expenseRepository.findAll();

        return ResponseEntity.ok(expenses);
    }

    @Transactional(rollbackFor = ExpenseNotFoundException.class)
    public ResponseEntity<APIResponse> deleteExpense(long id) {

        expenseRepository.findById(id)
                .orElseThrow(()-> new ExpenseNotFoundException("Expense not found for id " + id));

        expenseRepository.deleteById(id);
        return ResponseEntity.ok(new APIResponse("Expense deleted successfully"));
    }

    @Transactional(rollbackFor = ExpenseNotFoundException.class)
    public ResponseEntity<APIResponse> updateExpense(long id, ExpenseRequest expenseRequest) {

        Expense existingExpense = expenseRepository.findById(id)
                .orElseThrow(()-> new ExpenseNotFoundException("Expense not found for id " + id));

        isIncomeValid(expenseRequest.getIncome());
        isExpenseValid(expenseRequest.getExpense());

        Expense updatedExpense = expenseMapper.
                existingExpenseToUpdatedExpense(existingExpense, expenseRequest);
        expenseRepository.save(updatedExpense);
        return ResponseEntity.ok(new APIResponse("Expense updated successfully"));
    }

    private void isIncomeValid(double income) {
        if (income < 0) {
            throw new InvalidIncomeException("income must be greater than zero");
        }
    }

    private void isExpenseValid(double expense) {
        if(expense < 0) {
            throw new InvalidExpenseException("expense must be greater than zero");
        }
    }
}
