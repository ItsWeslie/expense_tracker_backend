package com.expenseTracker.mappers;

import com.expenseTracker.dto.ExpenseRequest;
import com.expenseTracker.model.Expense;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class ExpenseMapper implements Function<ExpenseRequest, Expense> {

    @Override
    public Expense apply(ExpenseRequest expenseRequest) {
        return Expense
                .builder()
                .date(expenseRequest.getDate())
                .day(expenseRequest.getDay())
                .month(expenseRequest.getMonth())
                .income(expenseRequest.getIncome())
                .expense(expenseRequest.getExpense())
                .category(expenseRequest.getCategory())
                .paymentMode(expenseRequest.getPaymentMode())
                .description(expenseRequest.getDescription())
                .build();
    }

    public Expense existingExpenseToUpdatedExpense(Expense expense,
                                                   ExpenseRequest expenseRequest) {
        return Expense
                .builder()
                .date(expenseRequest.getDate())
                .day(expenseRequest.getDay())
                .month(expenseRequest.getMonth())
                .income(expenseRequest.getIncome())
                .expense(expenseRequest.getExpense())
                .category(expenseRequest.getCategory())
                .paymentMode(expenseRequest.getPaymentMode())
                .description(expenseRequest.getDescription())
                .build();
    }
}
