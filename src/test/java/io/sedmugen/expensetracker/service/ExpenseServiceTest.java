package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.ExpenseRequestDTO;
import io.sedmugen.expensetracker.dto.ExpenseResponseDTO;
import io.sedmugen.expensetracker.entity.Category;
import io.sedmugen.expensetracker.entity.Expense;
import io.sedmugen.expensetracker.entity.Member;
import io.sedmugen.expensetracker.repository.CategoryRepository;
import io.sedmugen.expensetracker.repository.ExpenseRepository;
import io.sedmugen.expensetracker.repository.MemberRepository;
import io.sedmugen.expensetracker.service.impl.ExpenseServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private MemberRepository memberRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ExpenseServiceImpl expenseService;

    private Member member;
    private Category category;
    private Expense expense;
    private ExpenseRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        member = Member.builder().id(1).firstName("Alice").email("alice@example.com").build();
        category = Category.builder().id(1).name("Travel").description("Business trip").build();

        expense = Expense.builder()
                .id(100)
                .date(LocalDate.of(2026, 8, 9))
                .amount(new BigDecimal("150.50"))
                .description("Flight ticket")
                .member(member)
                .category(category)
                .build();

        requestDTO = ExpenseRequestDTO.builder()
                .date(LocalDate.of(2026, 8, 9))
                .amount(new BigDecimal("150.50"))
                .description("Flight ticket")
                .memberId(1)
                .categoryId(1)
                .build();
    }

    @Test
    @DisplayName("Should return all expenses")
    void getAllExpenses_ShouldReturnList() {
        when(expenseRepository.findAll()).thenReturn(List.of(expense));

        List<ExpenseResponseDTO> result = expenseService.getAllExpenses();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAmount()).isEqualByComparingTo("150.50");
        assertThat(result.get(0).getMember().getFirstName()).isEqualTo("Alice");
    }

    @Test
    @DisplayName("Should add expense successfully")
    void addExpense_WhenValid_ShouldSaveExpense() {
        when(memberRepository.findById(1)).thenReturn(Optional.of(member));
        when(categoryRepository.findById(1)).thenReturn(Optional.of(category));
        when(expenseRepository.save(any(Expense.class))).thenReturn(expense);

        ExpenseResponseDTO created = expenseService.addExpense(requestDTO);

        assertThat(created.getId()).isEqualTo(100);
        assertThat(created.getCategory().getName()).isEqualTo("Travel");
        verify(expenseRepository, times(1)).save(any(Expense.class));
    }
}
