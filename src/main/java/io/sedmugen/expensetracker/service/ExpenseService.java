package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.ExpenseRequestDTO;
import io.sedmugen.expensetracker.dto.ExpenseResponseDTO;

import java.util.List;

/**
 * Service interface defining expense record management and member/category lookup operations.
 */
public interface ExpenseService {
    /**
     * Retrieves all recorded expenses.
     *
     * @return list of expense response DTOs
     */
    List<ExpenseResponseDTO> getAllExpenses();

    /**
     * Retrieves expense details by expense ID.
     *
     * @param id target expense ID
     * @return expense response DTO
     */
    ExpenseResponseDTO getExpenseById(Integer id);

    /**
     * Retrieves all expenses associated with a specific member.
     *
     * @param memberId target member ID
     * @return list of expense response DTOs
     */
    List<ExpenseResponseDTO> getExpensesByMember(Integer memberId);

    /**
     * Retrieves all expenses associated with a specific category.
     *
     * @param categoryId target category ID
     * @return list of expense response DTOs
     */
    List<ExpenseResponseDTO> getExpensesByCategory(Integer categoryId);

    /**
     * Records a new expense linked to a member and category.
     *
     * @param requestDTO creation payload
     * @return created expense response DTO
     */
    ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDTO);

    /**
     * Updates an existing expense record.
     *
     * @param id target expense ID
     * @param requestDTO update payload
     * @return updated expense response DTO
     */
    ExpenseResponseDTO updateExpense(Integer id, ExpenseRequestDTO requestDTO);

    /**
     * Deletes an expense by ID.
     *
     * @param id target expense ID
     */
    void deleteExpense(Integer id);
}

