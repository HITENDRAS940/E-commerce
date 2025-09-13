package com.hitendra.ecommerce.service;

import com.hitendra.ecommerce.model.Category;

import java.util.List;


public interface CategoryService {
    List<Category> getAllCategories();

    void createCategory(Category category);

    String deleteCategory(Long categoryID);

    Category updateCategory(Category category, Long categoryID);
}
