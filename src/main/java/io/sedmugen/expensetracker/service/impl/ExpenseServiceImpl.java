package io.sedmugen.expensetracker.service.impl;

import io.sedmugen.expensetracker.dto.CategoryResponseDTO;
import io.sedmugen.expensetracker.dto.ExpenseRequestDTO;
import io.sedmugen.expensetracker.dto.ExpenseResponseDTO;
import io.sedmugen.expensetracker.dto.MemberResponseDTO;
import io.sedmugen.expensetracker.entity.Category;
import io.sedmugen.expensetracker.entity.Expense;
import io.sedmugen.expensetracker.entity.Member;
import io.sedmugen.expensetracker.exception.ResourceNotFoundException;
import io.sedmugen.expensetracker.repository.CategoryRepository;
import io.sedmugen.expensetracker.repository.ExpenseRepository;
import io.sedmugen.expensetracker.repository.MemberRepository;
import io.sedmugen.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing expense records, executing member and category reference resolution,
 * and mapping between Expense entities and DTOs.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExpenseServiceImpl implements ExpenseService {


    private final ExpenseRepository expenseRepository;
    private final MemberRepository memberRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public List<ExpenseResponseDTO> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseResponseDTO getExpenseById(Integer id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", id));
        return mapToResponseDTO(expense);
    }

    @Override
    public List<ExpenseResponseDTO> getExpensesByMember(Integer memberId) {
        if (!memberRepository.existsById(memberId)) {
            throw new ResourceNotFoundException("Member", "id", memberId);
        }
        return expenseRepository.findByMember_Id(memberId).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponseDTO> getExpensesByCategory(Integer categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new ResourceNotFoundException("Category", "id", categoryId);
        }
        return expenseRepository.findByCategory_Id(categoryId).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExpenseResponseDTO addExpense(ExpenseRequestDTO requestDTO) {
        Member member = memberRepository.findById(requestDTO.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member", "id", requestDTO.getMemberId()));

        Category category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", requestDTO.getCategoryId()));

        Expense expense = Expense.builder()
                .date(requestDTO.getDate())
                .amount(requestDTO.getAmount())
                .description(requestDTO.getDescription())
                .member(member)
                .category(category)
                .build();

        Expense saved = expenseRepository.save(expense);
        return mapToResponseDTO(saved);
    }

    @Override
    @Transactional
    public ExpenseResponseDTO updateExpense(Integer id, ExpenseRequestDTO requestDTO) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", id));

        Member member = memberRepository.findById(requestDTO.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member", "id", requestDTO.getMemberId()));

        Category category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", requestDTO.getCategoryId()));

        expense.setDate(requestDTO.getDate());
        expense.setAmount(requestDTO.getAmount());
        expense.setDescription(requestDTO.getDescription());
        expense.setMember(member);
        expense.setCategory(category);

        Expense updated = expenseRepository.save(expense);
        return mapToResponseDTO(updated);
    }

    @Override
    @Transactional
    public void deleteExpense(Integer id) {
        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Expense", "id", id);
        }
        expenseRepository.deleteById(id);
    }

    private ExpenseResponseDTO mapToResponseDTO(Expense expense) {
        MemberResponseDTO memberDTO = MemberResponseDTO.builder()
                .id(expense.getMember().getId())
                .firstName(expense.getMember().getFirstName())
                .email(expense.getMember().getEmail())
                .build();

        CategoryResponseDTO categoryDTO = CategoryResponseDTO.builder()
                .id(expense.getCategory().getId())
                .name(expense.getCategory().getName())
                .description(expense.getCategory().getDescription())
                .build();

        return ExpenseResponseDTO.builder()
                .id(expense.getId())
                .date(expense.getDate())
                .amount(expense.getAmount())
                .description(expense.getDescription())
                .member(memberDTO)
                .category(categoryDTO)
                .build();
    }
}
