package com.barath.spendy.service.impl;

import com.barath.spendy.dto.ExpenseCategoryDTO;
import com.barath.spendy.model.ExpenseCategory;
import com.barath.spendy.repository.CategoryRepository;
import com.barath.spendy.service.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<ExpenseCategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseCategoryDTO addCategory(String name) {
        ExpenseCategory category = new ExpenseCategory();
        category.setName(name);
        
        ExpenseCategory savedCategory = categoryRepository.save(category);
        return convertToDTO(savedCategory);
    }

    private ExpenseCategoryDTO convertToDTO(ExpenseCategory category) {
        ExpenseCategoryDTO dto = new ExpenseCategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }
}
