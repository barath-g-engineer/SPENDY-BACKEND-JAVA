package com.barath.spendy.controller;

import com.barath.spendy.dto.ExpenseCategoryDTO;
import com.barath.spendy.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class ExpenseCategoryController {

     private final CategoryService categoryService;

     public ExpenseCategoryController(CategoryService categoryService) {
          this.categoryService = categoryService;
     }

     @GetMapping
     public ResponseEntity<List<ExpenseCategoryDTO>> getAllCategories() {
          List<ExpenseCategoryDTO> categories = categoryService.getAllCategories();
          return ResponseEntity.ok(categories);
     }

     @PostMapping
     public ResponseEntity<ExpenseCategoryDTO> addCategory(@RequestParam String name) {
          ExpenseCategoryDTO category = categoryService.addCategory(name);
          return new ResponseEntity<>(category, HttpStatus.CREATED);
     }
}
