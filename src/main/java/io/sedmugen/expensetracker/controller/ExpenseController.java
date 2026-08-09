package io.sedmugen.expensetracker.controller;

import io.sedmugen.expensetracker.dto.ExpenseRequestDTO;
import io.sedmugen.expensetracker.dto.ExpenseResponseDTO;
import io.sedmugen.expensetracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing financial expenses, line items, and member/category querying.
 */
@RestController
@RequestMapping({"/api/v1/expenses", "/api/expenses"})
@RequiredArgsConstructor
@CrossOrigin
@Tag(name = "Expenses", description = "Endpoints for recording, querying, updating, and deleting expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    /**
     * Retrieves all recorded expenses.
     *
     * @return list of expense responses
     */
    @Operation(summary = "Fetch all expenses", description = "Retrieves a list of all recorded expenses in the system")
    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    /**
     * Retrieves expense details by expense ID.
     *
     * @param id target expense ID
     * @return expense response
     */
    @Operation(summary = "Get expense by ID", description = "Retrieves details for a specific expense by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> getExpenseById(@PathVariable Integer id) {
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    /**
     * Retrieves all expenses associated with a specific member.
     *
     * @param id target member ID
     * @return list of expense responses for member
     */
    @Operation(summary = "Get expenses by member", description = "Retrieves all expenses assigned to a specific member ID")
    @GetMapping("/member/{id}")
    public ResponseEntity<List<ExpenseResponseDTO>> getExpensesByMember(@PathVariable Integer id) {
        return ResponseEntity.ok(expenseService.getExpensesByMember(id));
    }

    /**
     * Retrieves all expenses associated with a specific category.
     *
     * @param id target category ID
     * @return list of expense responses for category
     */
    @Operation(summary = "Get expenses by category", description = "Retrieves all expenses assigned to a specific category ID")
    @GetMapping("/category/{id}")
    public ResponseEntity<List<ExpenseResponseDTO>> getExpensesByCategory(@PathVariable Integer id) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(id));
    }

    /**
     * Records a new financial expense.
     *
     * @param requestDTO creation payload
     * @return created expense response
     */
    @Operation(summary = "Record expense", description = "Records a new expense linked to a member and category")
    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> addExpense(@Valid @RequestBody ExpenseRequestDTO requestDTO) {
        ExpenseResponseDTO created = expenseService.addExpense(requestDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    /**
     * Updates an existing financial expense.
     *
     * @param id target expense ID
     * @param requestDTO update payload
     * @return updated expense response
     */
    @Operation(summary = "Update expense", description = "Updates details for an existing recorded expense")
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(
            @PathVariable Integer id,
            @Valid @RequestBody ExpenseRequestDTO requestDTO) {
        return ResponseEntity.ok(expenseService.updateExpense(id, requestDTO));
    }

    /**
     * Deletes an expense by ID.
     *
     * @param id target expense ID
     * @return 204 No Content response
     */
    @Operation(summary = "Delete expense", description = "Deletes an expense record from the system by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Integer id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}

