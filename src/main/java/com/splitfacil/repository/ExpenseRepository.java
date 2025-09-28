package com.splitfacil.repository;
import com.splitfacil.domain.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
  List<Expense> findByGroupId(Long groupId);
}
