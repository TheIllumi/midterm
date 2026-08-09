package io.sedmugen.expensetracker.controller;

import io.sedmugen.expensetracker.dto.MemberRequestDTO;
import io.sedmugen.expensetracker.dto.MemberResponseDTO;
import io.sedmugen.expensetracker.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing group members in the Expense Tracker system.
 */
@RestController
@RequestMapping({"/api/v1/members", "/api/members"})
@RequiredArgsConstructor
@CrossOrigin
@Tag(name = "Members", description = "Endpoints for managing group member registration and profiles")
public class MemberController {

    private final MemberService memberService;

    /**
     * Retrieves all registered members.
     *
     * @return list of member responses
     */
    @Operation(summary = "Fetch all members", description = "Retrieves a list of all members in the system")
    @GetMapping
    public ResponseEntity<List<MemberResponseDTO>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    /**
     * Retrieves member details by member ID.
     *
     * @param id target member ID
     * @return member response
     */
    @Operation(summary = "Get member by ID", description = "Retrieves details for a specific member by ID")
    @GetMapping("/{id}")
    public ResponseEntity<MemberResponseDTO> getMemberById(@PathVariable Integer id) {
        return ResponseEntity.ok(memberService.getMemberById(id));
    }

    /**
     * Registers a new member.
     *
     * @param requestDTO creation payload
     * @return created member response
     */
    @Operation(summary = "Register member", description = "Registers a new member with a unique email address")
    @PostMapping
    public ResponseEntity<MemberResponseDTO> createMember(@Valid @RequestBody MemberRequestDTO requestDTO) {
        MemberResponseDTO created = memberService.createMember(requestDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    /**
     * Updates an existing member profile.
     *
     * @param id target member ID
     * @param requestDTO update payload
     * @return updated member response
     */
    @Operation(summary = "Update member", description = "Updates details for an existing member")
    @PutMapping("/{id}")
    public ResponseEntity<MemberResponseDTO> updateMember(
            @PathVariable Integer id,
            @Valid @RequestBody MemberRequestDTO requestDTO) {
        return ResponseEntity.ok(memberService.updateMember(id, requestDTO));
    }

    /**
     * Deletes a member by ID.
     *
     * @param id target member ID
     * @return 204 No Content response
     */
    @Operation(summary = "Delete member", description = "Deletes a member from the system by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Integer id) {
        memberService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }
}

