package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.CategoryRequestDTO;
import io.sedmugen.expensetracker.dto.CategoryResponseDTO;

import java.util.List;

/**
 * Service interface defining category management business operations.
 */
public interface CategoryService {
    /**
     * Retrieves all expense categories.
     *
     * @return list of category response DTOs
     */
    List<CategoryResponseDTO> getAllCategories();

    /**
     * Retrieves category details by category ID.
     *
     * @param id target category ID
     * @return category response DTO
     */
    CategoryResponseDTO getCategoryById(Integer id);

    /**
     * Creates a new expense category.
     *
     * @param requestDTO creation payload
     * @return created category response DTO
     */
    CategoryResponseDTO createCategory(CategoryRequestDTO requestDTO);

    /**
     * Updates an existing expense category.
     *
     * @param id target category ID
     * @param requestDTO update payload
     * @return updated category response DTO
     */
    CategoryResponseDTO updateCategory(Integer id, CategoryRequestDTO requestDTO);

    /**
     * Deletes an expense category by ID.
     *
     * @param id target category ID
     */
    void deleteCategory(Integer id);
}

