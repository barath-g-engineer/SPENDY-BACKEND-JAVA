package com.barath.spendy.service;

import com.barath.spendy.dto.SubCategoryDTO;
import java.util.List;

public interface SubCategoryService {
    List<SubCategoryDTO> getAllSubCategories();
    List<SubCategoryDTO> getSubCategoriesByCategory(Integer categoryId);
    SubCategoryDTO addSubCategory(String name, Integer categoryId);
}
