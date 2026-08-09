package io.sedmugen.expensetracker.service;

import io.sedmugen.expensetracker.dto.MemberRequestDTO;
import io.sedmugen.expensetracker.dto.MemberResponseDTO;
import io.sedmugen.expensetracker.entity.Member;
import io.sedmugen.expensetracker.exception.DuplicateResourceException;
import io.sedmugen.expensetracker.exception.ResourceNotFoundException;
import io.sedmugen.expensetracker.repository.MemberRepository;
import io.sedmugen.expensetracker.service.impl.MemberServiceImpl;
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
class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @InjectMocks
    private MemberServiceImpl memberService;

    private Member member;
    private MemberRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        member = Member.builder()
                .id(1)
                .firstName("John")
                .email("john.doe@example.com")
                .build();

        requestDTO = MemberRequestDTO.builder()
                .firstName("John")
                .email("john.doe@example.com")
                .build();
    }

    @Test
    @DisplayName("Should return all members")
    void getAllMembers_ShouldReturnMemberList() {
        when(memberRepository.findAll()).thenReturn(List.of(member));

        List<MemberResponseDTO> members = memberService.getAllMembers();

        assertThat(members).hasSize(1);
        assertThat(members.get(0).getEmail()).isEqualTo("john.doe@example.com");
    }

    @Test
    @DisplayName("Should return member by ID when found")
    void getMemberById_WhenFound_ShouldReturnMember() {
        when(memberRepository.findById(1)).thenReturn(Optional.of(member));

        MemberResponseDTO response = memberService.getMemberById(1);

        assertThat(response.getId()).isEqualTo(1);
        assertThat(response.getFirstName()).isEqualTo("John");
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when member ID not found")
    void getMemberById_WhenNotFound_ShouldThrowException() {
        when(memberRepository.findById(99)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> memberService.getMemberById(99))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Member not found with id: '99'");
    }

    @Test
    @DisplayName("Should create new member successfully")
    void createMember_WhenValid_ShouldSaveMember() {
        when(memberRepository.existsByEmail(any())).thenReturn(false);
        when(memberRepository.save(any(Member.class))).thenReturn(member);

        MemberResponseDTO created = memberService.createMember(requestDTO);

        assertThat(created.getEmail()).isEqualTo("john.doe@example.com");
        verify(memberRepository, times(1)).save(any(Member.class));
    }

    @Test
    @DisplayName("Should throw DuplicateResourceException when email exists")
    void createMember_WhenDuplicateEmail_ShouldThrowException() {
        when(memberRepository.existsByEmail("john.doe@example.com")).thenReturn(true);

        assertThatThrownBy(() -> memberService.createMember(requestDTO))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("already exists");
    }
}
