package com.expenseTracker.exception;

import com.expenseTracker.dto.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidIncomeException.class)
    public ResponseEntity<APIResponse> invalidIncomeException(InvalidIncomeException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new APIResponse(e.getMessage()));
    }

    @ExceptionHandler(InvalidExpenseException.class)
    public ResponseEntity<APIResponse> invalidExpenseException(InvalidExpenseException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new APIResponse(e.getMessage()));
    }

    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<APIResponse> expenseNotFoundException(ExpenseNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new APIResponse(e.getMessage()));
    }

}
