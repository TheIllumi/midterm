package io.sedmugen.expensetracker.repository;

import io.sedmugen.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA Repository interface for Expense entity database operations.
 */
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    /**
     * Finds all expenses assigned to a specific member ID.
     *
     * @param memberId target member ID
     * @return list of matching Expense entities
     */
    List<Expense> findByMember_Id(Integer memberId);

    /**
     * Finds all expenses assigned to a specific category ID.
     *
     * @param categoryId target category ID
     * @return list of matching Expense entities
     */
    List<Expense> findByCategory_Id(Integer categoryId);
}

