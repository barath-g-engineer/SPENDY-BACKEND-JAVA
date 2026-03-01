package com.barath.spendy.service;

import com.barath.spendy.dto.ExpenseRequestDTO;
import com.barath.spendy.dto.ExpenseResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ExpenseService {
    ExpenseResponseDTO createExpense(ExpenseRequestDTO expenseRequestDTO);
    Page<ExpenseResponseDTO> getExpensesByUserId(Integer userId, Pageable pageable);
}
