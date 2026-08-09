package io.sedmugen.expensetracker.repository;

import io.sedmugen.expensetracker.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA Repository interface for Member entity database operations.
 */
@Repository
public interface MemberRepository extends JpaRepository<Member, Integer> {
    /**
     * Checks if a member exists with the given email address.
     *
     * @param email email to search for
     * @return true if member exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Finds a member by email address.
     *
     * @param email email to search for
     * @return Optional containing the Member if found
     */
    Optional<Member> findByEmail(String email);
}

