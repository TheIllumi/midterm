package io.sedmugen.expensetracker.repository;

import io.sedmugen.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    List<Expense> findByMember_Id(Integer memberId);
    List<Expense> findByCategory_Id(Integer categoryId);
}
