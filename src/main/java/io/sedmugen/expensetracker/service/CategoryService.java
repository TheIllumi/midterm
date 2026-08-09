package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.CategoryRequestDTO;
import io.sedmugen.expensetracker.dto.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    List<CategoryResponseDTO> getAllCategories();
    CategoryResponseDTO getCategoryById(Integer id);
    CategoryResponseDTO createCategory(CategoryRequestDTO requestDTO);
    CategoryResponseDTO updateCategory(Integer id, CategoryRequestDTO requestDTO);
    void deleteCategory(Integer id);
}
