package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.CategoryRequestDTO;
import io.sedmugen.expensetracker.dto.CategoryResponseDTO;
import io.sedmugen.expensetracker.entity.Category;
import io.sedmugen.expensetracker.exception.ResourceNotFoundException;
import io.sedmugen.expensetracker.repository.CategoryRepository;
import io.sedmugen.expensetracker.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private Category category;
    private CategoryRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        category = Category.builder()
                .id(1)
                .name("Groceries")
                .description("Food items")
                .build();

        requestDTO = CategoryRequestDTO.builder()
                .name("Groceries")
                .description("Food items")
                .build();
    }

    @Test
    @DisplayName("Should return all categories")
    void getAllCategories_ShouldReturnList() {
        when(categoryRepository.findAll()).thenReturn(List.of(category));

        List<CategoryResponseDTO> categories = categoryService.getAllCategories();

        assertThat(categories).hasSize(1);
        assertThat(categories.get(0).getName()).isEqualTo("Groceries");
    }

    @Test
    @DisplayName("Should return category by ID when found")
    void getCategoryById_WhenFound_ShouldReturnCategory() {
        when(categoryRepository.findById(1)).thenReturn(Optional.of(category));

        CategoryResponseDTO response = categoryService.getCategoryById(1);

        assertThat(response.getId()).isEqualTo(1);
        assertThat(response.getName()).isEqualTo("Groceries");
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when category not found")
    void getCategoryById_WhenNotFound_ShouldThrowException() {
        when(categoryRepository.findById(99)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> categoryService.getCategoryById(99))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
