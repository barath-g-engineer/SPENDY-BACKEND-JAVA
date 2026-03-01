
package com.barath.spendy.controller;

import com.barath.spendy.dto.SubCategoryDTO;
import com.barath.spendy.service.SubCategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subcategories")
public class SubCategoryController {

     private final SubCategoryService subCategoryService;

     public SubCategoryController(SubCategoryService subCategoryService) {
          this.subCategoryService = subCategoryService;
     }

     @GetMapping
     public ResponseEntity<List<SubCategoryDTO>> getAllSubCategories() {
          List<SubCategoryDTO> subCategories = subCategoryService.getAllSubCategories();
          return ResponseEntity.ok(subCategories);
     }

     @GetMapping("/category/{categoryId}")
     public ResponseEntity<List<SubCategoryDTO>> getSubCategoriesByCategory(@PathVariable Integer categoryId) {
          List<SubCategoryDTO> subCategories = subCategoryService.getSubCategoriesByCategory(categoryId);
          return ResponseEntity.ok(subCategories);
     }

     @PostMapping
     public ResponseEntity<SubCategoryDTO> addSubCategory(@RequestParam String name, @RequestParam Integer categoryId) {
          SubCategoryDTO subCategory = subCategoryService.addSubCategory(name, categoryId);
          return new ResponseEntity<>(subCategory, HttpStatus.CREATED);
     }
}
