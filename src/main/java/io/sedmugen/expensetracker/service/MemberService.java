package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.MemberRequestDTO;
import io.sedmugen.expensetracker.dto.MemberResponseDTO;

import java.util.List;

public interface MemberService {
    List<MemberResponseDTO> getAllMembers();
    MemberResponseDTO getMemberById(Integer id);
    MemberResponseDTO createMember(MemberRequestDTO requestDTO);
    MemberResponseDTO updateMember(Integer id, MemberRequestDTO requestDTO);
    void deleteMember(Integer id);
}
