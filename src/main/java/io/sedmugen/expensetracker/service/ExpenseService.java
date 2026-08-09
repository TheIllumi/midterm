package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.ExpenseRequestDTO;
import io.sedmugen.expensetracker.dto.ExpenseResponseDTO;

import java.util.List;

public interface ExpenseService {
    List<ExpenseResponseDTO> getAllExpenses();
    ExpenseResponseDTO getExpenseById(Integer id);
    List<ExpenseResponseDTO> getExpensesByMember(Integer memberId);
    List<ExpenseResponseDTO> getExpensesByCategory(Integer categoryId);
    ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDTO);
    ExpenseResponseDTO updateExpense(Integer id, ExpenseRequestDTO requestDTO);
    void deleteExpense(Integer id);
}
