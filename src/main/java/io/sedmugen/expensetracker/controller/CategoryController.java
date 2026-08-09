package io.sedmugen.expensetracker.controller;

import io.sedmugen.expensetracker.dto.CategoryRequestDTO;
import io.sedmugen.expensetracker.dto.CategoryResponseDTO;
import io.sedmugen.expensetracker.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing expense categories in the Expense Tracker system.
 */
@RestController
@RequestMapping({"/api/v1/categories", "/api/categories"})
@RequiredArgsConstructor
@CrossOrigin
@Tag(name = "Categories", description = "Endpoints for managing expense categories")
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * Retrieves all expense categories.
     *
     * @return list of category responses
     */
    @Operation(summary = "Fetch all categories", description = "Retrieves a list of all expense categories")
    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    /**
     * Retrieves category details by category ID.
     *
     * @param id target category ID
     * @return category response
     */
    @Operation(summary = "Get category by ID", description = "Retrieves details for a specific category by ID")
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }

    /**
     * Creates a new expense category.
     *
     * @param requestDTO creation payload
     * @return created category response
     */
    @Operation(summary = "Create category", description = "Creates a new unique expense category")
    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO requestDTO) {
        CategoryResponseDTO created = categoryService.createCategory(requestDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    /**
     * Updates an existing expense category.
     *
     * @param id target category ID
     * @param requestDTO update payload
     * @return updated category response
     */
    @Operation(summary = "Update category", description = "Updates details for an existing category")
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(
            @PathVariable Integer id,
            @Valid @RequestBody CategoryRequestDTO requestDTO) {
        return ResponseEntity.ok(categoryService.updateCategory(id, requestDTO));
    }

    /**
     * Deletes an expense category by ID.
     *
     * @param id target category ID
     * @return 204 No Content response
     */
    @Operation(summary = "Delete category", description = "Deletes an expense category by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}

