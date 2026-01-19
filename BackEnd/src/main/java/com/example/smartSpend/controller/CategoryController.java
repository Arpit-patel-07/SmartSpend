package com.example.smartSpend.controller;

import com.example.smartSpend.converter.CategoryConverter;
import com.example.smartSpend.dtos.CategoryRequest;
import com.example.smartSpend.dtos.CategoryResponse;
import com.example.smartSpend.entity.Category;
import com.example.smartSpend.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/create")
    public ResponseEntity<CategoryResponse> creteCategory(@RequestBody CategoryRequest categoryRequest){
        Category category = CategoryConverter.categoryRequestToCategory(categoryRequest);
        return new ResponseEntity<>(categoryService.saveCategory(category), HttpStatus.CREATED);
    }

    @PostMapping("/getAll")
    public ResponseEntity<List<CategoryResponse>> getAllCategoriesByCurrentUser(){
        return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatus.OK);
    }

    @PostMapping("/getAllByType/{type}")
    public ResponseEntity<List<CategoryResponse>> getAllCategoriesOfCurrentUserByType(@PathVariable("type") String type){
        return new ResponseEntity<>(categoryService.getAllCategoriesOfCurrentUserByType(type),HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<String>  updateCategories(@RequestBody CategoryRequest categoryRequest, @RequestParam("id") Long id){
        Category category = CategoryConverter.categoryRequestToCategory(categoryRequest);
        return new ResponseEntity<>(categoryService.updateCategory(category,id),HttpStatus.OK);
    }
}
