package io.sedmugen.expensetracker.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseResponseDTO {
    private Integer id;
    private LocalDate date;
    private BigDecimal amount;
    private String description;
    private MemberResponseDTO member;
    private CategoryResponseDTO category;
}
