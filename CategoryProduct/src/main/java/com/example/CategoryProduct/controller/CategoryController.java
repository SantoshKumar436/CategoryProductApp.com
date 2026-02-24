package com.example.CategoryProduct.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CategoryProduct.entity.Category;
import com.example.CategoryProduct.service.CategoryService;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @PostMapping
    public Category createCategory(@RequestBody Category category){
        return categoryService.create(category);
    }
    @GetMapping
    public List<Category> findAll(){
        return categoryService.findAll();
    }
    @PutMapping("/{id}")
    public Category updateById(@PathVariable Long id,
                               @RequestBody Category category){
        return categoryService.updateById(id, category);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        categoryService.deleteById(id);
    }
}
