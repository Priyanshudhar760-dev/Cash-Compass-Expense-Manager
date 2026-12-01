package com.expensemanager.service;

import org.springframework.data.domain.Page;


import com.expensemanager.dto.AddExpenseRequest;
import com.expensemanager.dto.ExpenseFilterRequest;
import com.expensemanager.dto.ExpenseResponse;
import com.expensemanager.dto.ExpenseSummaryResponse;
import com.expensemanager.dto.UpdateExpenseRequest;

public interface ExpenseService {

    com.expensemanager.dto.ApiResponse<ExpenseResponse> addExpense(
            AddExpenseRequest request);

    com.expensemanager.dto.ApiResponse<Page<ExpenseResponse>> getAllExpenses(
            int page,
            int size,
            String sortBy,
            String direction);

    com.expensemanager.dto.ApiResponse<ExpenseResponse> getExpenseById(
            Long id);

    com.expensemanager.dto.ApiResponse<ExpenseResponse> updateExpense(
            Long id,
            UpdateExpenseRequest request);

    com.expensemanager.dto.ApiResponse<Void> deleteExpense(
            Long id);

    com.expensemanager.dto.ApiResponse<Page<ExpenseResponse>> searchAndFilter(
            ExpenseFilterRequest request);

    com.expensemanager.dto.ApiResponse<ExpenseSummaryResponse> getMonthlySummary(
            int year,
            int month);

    com.expensemanager.dto.ApiResponse<ExpenseSummaryResponse> getYearlySummary(
            int year);
}