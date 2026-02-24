package com.example.CategoryProduct.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CategoryProduct.entity.Category;

public interface CategoryRepository extends JpaRepository<Category,Long> {

}
