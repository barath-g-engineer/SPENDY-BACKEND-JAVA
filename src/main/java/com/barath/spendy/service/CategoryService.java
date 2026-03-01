package com.barath.spendy.service;

import com.barath.spendy.dto.ExpenseCategoryDTO;
import java.util.List;

public interface CategoryService {
    List<ExpenseCategoryDTO> getAllCategories();
    ExpenseCategoryDTO addCategory(String name);
}
