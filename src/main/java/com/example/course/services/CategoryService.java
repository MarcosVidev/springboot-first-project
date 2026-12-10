package com.example.course.services;

import com.example.course.entities.Category;
import com.example.course.repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
    public Category findById(Long Id){
        Optional<Category> cate = categoryRepository.findById(Id);
        return cate.get();
    }
}
