package io.sedmugen.expensetracker.service.impl;

import io.sedmugen.expensetracker.dto.MemberRequestDTO;
import io.sedmugen.expensetracker.dto.MemberResponseDTO;
import io.sedmugen.expensetracker.entity.Member;
import io.sedmugen.expensetracker.exception.DuplicateResourceException;
import io.sedmugen.expensetracker.exception.ResourceNotFoundException;
import io.sedmugen.expensetracker.repository.MemberRepository;
import io.sedmugen.expensetracker.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing member records, email uniqueness validation,
 * and mapping between Member entities and DTOs.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberServiceImpl implements MemberService {


    private final MemberRepository memberRepository;

    @Override
    public List<MemberResponseDTO> getAllMembers() {
        return memberRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MemberResponseDTO getMemberById(Integer id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", "id", id));
        return mapToResponseDTO(member);
    }

    @Override
    @Transactional
    public MemberResponseDTO createMember(MemberRequestDTO requestDTO) {
        if (memberRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Member with email '" + requestDTO.getEmail() + "' already exists");
        }

        Member member = Member.builder()
                .firstName(requestDTO.getFirstName())
                .email(requestDTO.getEmail())
                .build();

        Member saved = memberRepository.save(member);
        return mapToResponseDTO(saved);
    }

    @Override
    @Transactional
    public MemberResponseDTO updateMember(Integer id, MemberRequestDTO requestDTO) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", "id", id));

        if (!member.getEmail().equalsIgnoreCase(requestDTO.getEmail()) &&
                memberRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Member with email '" + requestDTO.getEmail() + "' already exists");
        }

        member.setFirstName(requestDTO.getFirstName());
        member.setEmail(requestDTO.getEmail());

        Member updated = memberRepository.save(member);
        return mapToResponseDTO(updated);
    }

    @Override
    @Transactional
    public void deleteMember(Integer id) {
        if (!memberRepository.existsById(id)) {
            throw new ResourceNotFoundException("Member", "id", id);
        }
        memberRepository.deleteById(id);
    }

    private MemberResponseDTO mapToResponseDTO(Member member) {
        return MemberResponseDTO.builder()
                .id(member.getId())
                .firstName(member.getFirstName())
                .email(member.getEmail())
                .build();
    }
}
