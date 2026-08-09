package io.sedmugen.expensetracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.sedmugen.expensetracker.dto.CategoryRequestDTO;
import io.sedmugen.expensetracker.dto.ExpenseRequestDTO;
import io.sedmugen.expensetracker.dto.MemberRequestDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class ExpenseControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should create member, category, and expense successfully via REST endpoints")
    void fullExpenseWorkflow_ShouldSucceed() throws Exception {
        // 1. Create Member
        MemberRequestDTO memberRequest = MemberRequestDTO.builder()
                .firstName("Bob")
                .email("bob.smith@example.com")
                .build();

        mockMvc.perform(post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(memberRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.email").value("bob.smith@example.com"));

        // 2. Create Category
        CategoryRequestDTO categoryRequest = CategoryRequestDTO.builder()
                .name("Office Supplies")
                .description("Stationery and desk equipment")
                .build();

        mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(categoryRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Office Supplies"));

        // 3. Create Expense
        ExpenseRequestDTO expenseRequest = ExpenseRequestDTO.builder()
                .date(LocalDate.of(2026, 8, 9))
                .amount(new BigDecimal("89.99"))
                .description("Ergonomic Keyboard")
                .memberId(1)
                .categoryId(1)
                .build();

        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(expenseRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.amount").value(89.99))
                .andExpect(jsonPath("$.member.firstName").value("Bob"))
                .andExpect(jsonPath("$.category.name").value("Office Supplies"));

        // 4. Get All Expenses
        mockMvc.perform(get("/api/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
