package com.barath.spendy.service.impl;

import com.barath.spendy.dto.ExpenseRequestDTO;
import com.barath.spendy.dto.ExpenseResponseDTO;
import com.barath.spendy.model.Expense;
import com.barath.spendy.model.User;
import com.barath.spendy.model.ExpenseCategory;
import com.barath.spendy.model.SubCategory;
import com.barath.spendy.repository.ExpenseRepository;
import com.barath.spendy.repository.UserRepository;
import com.barath.spendy.repository.CategoryRepository;
import com.barath.spendy.repository.SubCategoryRepository;
import com.barath.spendy.service.ExpenseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository, 
                            UserRepository userRepository,
                            CategoryRepository categoryRepository,
                            SubCategoryRepository subCategoryRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public ExpenseResponseDTO createExpense(ExpenseRequestDTO requestDTO) {
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        ExpenseCategory category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        SubCategory subCategory = subCategoryRepository.findById(requestDTO.getSubCategoryId())
                .orElseThrow(() -> new RuntimeException("SubCategory not found"));

        Expense expense = new Expense();
        expense.setUser(user);
        expense.setAmount(requestDTO.getAmount());
        expense.setDescription(requestDTO.getDescription());
        expense.setCategory(category);
        expense.setSubCategory(subCategory);
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUpdatedAt(LocalDateTime.now());

        Expense savedExpense = expenseRepository.save(expense);
        return convertToResponseDTO(savedExpense);
    }

    @Override
    public Page<ExpenseResponseDTO> getExpensesByUserId(Integer userId, Pageable pageable) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return expenseRepository.findByUser(user, pageable)
                .map(this::convertToResponseDTO);
    }

    private ExpenseResponseDTO convertToResponseDTO(Expense expense) {
        ExpenseResponseDTO dto = new ExpenseResponseDTO();
        dto.setId(expense.getId());
        dto.setUserId(expense.getUser().getId());
        dto.setAmount(expense.getAmount());
        dto.setDescription(expense.getDescription());
        dto.setCategoryId(expense.getCategory().getId());
        dto.setCategoryName(expense.getCategory().getName());
        dto.setSubCategoryId(expense.getSubCategory().getId());
        dto.setSubCategoryName(expense.getSubCategory().getName());
        dto.setCreatedAt(expense.getCreatedAt());
        dto.setUpdatedAt(expense.getUpdatedAt());
        return dto;
    }
}
