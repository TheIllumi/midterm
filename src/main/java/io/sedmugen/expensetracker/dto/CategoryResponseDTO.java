package io.sedmugen.expensetracker.dto;

import lombok.*;

/**
 * Data Transfer Object for expense category responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponseDTO {

    private Integer id;
    private String name;
    private String description;
}
