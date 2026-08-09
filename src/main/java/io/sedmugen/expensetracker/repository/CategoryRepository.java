package io.sedmugen.expensetracker.repository;

import io.sedmugen.expensetracker.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA Repository interface for Category entity database operations.
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    /**
     * Checks if a category exists with the given name.
     *
     * @param name category name to search for
     * @return true if category exists, false otherwise
     */
    boolean existsByName(String name);

    /**
     * Finds a category by name.
     *
     * @param name category name to search for
     * @return Optional containing the Category if found
     */
    Optional<Category> findByName(String name);
}

