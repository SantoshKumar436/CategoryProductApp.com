package com.example.CategoryProduct.service;


import org.springframework.stereotype.Service;
import java.util.List;

import com.example.CategoryProduct.entity.Category;
import com.example.CategoryProduct.repository.CategoryRepository;

@Service   
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category create(Category category){
        return categoryRepository.save(category);
    }

    public List<Category> getAll(){
        return categoryRepository.findAll();
    }

    public void delete(Long id){
        categoryRepository.deleteById(id);
    }

    public Long getCount(){
        return categoryRepository.count();
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category updateById(Long id,  Category category) {
        Category existingCategory = categoryRepository
            .findById(id)
            .orElseThrow(()-> new RuntimeException("Category not found with id: "+id));
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());
        return categoryRepository.save(existingCategory);

    }

    public void deleteById(Long id) {
       Category existingCategory = categoryRepository
            .findById(id)  
            .orElseThrow(()-> new RuntimeException("Category not found with id: "+id));
        categoryRepository.deleteById(id);
    }
}
