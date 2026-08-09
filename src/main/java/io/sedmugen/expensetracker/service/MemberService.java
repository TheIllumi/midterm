package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.MemberRequestDTO;
import io.sedmugen.expensetracker.dto.MemberResponseDTO;

import java.util.List;

/**
 * Service interface defining member management business operations.
 */
public interface MemberService {
    /**
     * Retrieves all registered members.
     *
     * @return list of member response DTOs
     */
    List<MemberResponseDTO> getAllMembers();

    /**
     * Retrieves member details by member ID.
     *
     * @param id target member ID
     * @return member response DTO
     */
    MemberResponseDTO getMemberById(Integer id);

    /**
     * Registers a new member.
     *
     * @param requestDTO creation payload
     * @return created member response DTO
     */
    MemberResponseDTO createMember(MemberRequestDTO requestDTO);

    /**
     * Updates an existing member profile.
     *
     * @param id target member ID
     * @param requestDTO update payload
     * @return updated member response DTO
     */
    MemberResponseDTO updateMember(Integer id, MemberRequestDTO requestDTO);

    /**
     * Deletes a member by ID.
     *
     * @param id target member ID
     */
    void deleteMember(Integer id);
}

