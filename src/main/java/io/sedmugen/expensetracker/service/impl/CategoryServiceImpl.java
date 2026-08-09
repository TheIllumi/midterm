package io.sedmugen.expensetracker.service.impl;

import io.sedmugen.expensetracker.dto.CategoryRequestDTO;
import io.sedmugen.expensetracker.dto.CategoryResponseDTO;
import io.sedmugen.expensetracker.entity.Category;
import io.sedmugen.expensetracker.exception.DuplicateResourceException;
import io.sedmugen.expensetracker.exception.ResourceNotFoundException;
import io.sedmugen.expensetracker.repository.CategoryRepository;
import io.sedmugen.expensetracker.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing expense category records, uniqueness validation,
 * and mapping between Category entities and DTOs.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryServiceImpl implements CategoryService {


    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDTO getCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));
        return mapToResponseDTO(category);
    }

    @Override
    @Transactional
    public CategoryResponseDTO createCategory(CategoryRequestDTO requestDTO) {
        if (categoryRepository.existsByName(requestDTO.getName())) {
            throw new DuplicateResourceException("Category with name '" + requestDTO.getName() + "' already exists");
        }

        Category category = Category.builder()
                .name(requestDTO.getName())
                .description(requestDTO.getDescription())
                .build();

        Category saved = categoryRepository.save(category);
        return mapToResponseDTO(saved);
    }

    @Override
    @Transactional
    public CategoryResponseDTO updateCategory(Integer id, CategoryRequestDTO requestDTO) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        if (!category.getName().equalsIgnoreCase(requestDTO.getName()) &&
                categoryRepository.existsByName(requestDTO.getName())) {
            throw new DuplicateResourceException("Category with name '" + requestDTO.getName() + "' already exists");
        }

        category.setName(requestDTO.getName());
        category.setDescription(requestDTO.getDescription());

        Category updated = categoryRepository.save(category);
        return mapToResponseDTO(updated);
    }

    @Override
    @Transactional
    public void deleteCategory(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category", "id", id);
        }
        categoryRepository.deleteById(id);
    }

    private CategoryResponseDTO mapToResponseDTO(Category category) {
        return CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }
}
