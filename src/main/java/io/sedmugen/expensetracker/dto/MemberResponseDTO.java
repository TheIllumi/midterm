package io.sedmugen.expensetracker.dto;

import lombok.*;

/**
 * Data Transfer Object for member responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberResponseDTO {

    private Integer id;
    private String firstName;
    private String email;
}
