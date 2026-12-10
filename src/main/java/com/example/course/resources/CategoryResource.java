package com.example.course.resources;

import com.example.course.entities.Category;
import com.example.course.services.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Controller e Resource é a mesma coisa!!
@RestController
@RequestMapping("/v1/categories")
public class CategoryResource {
    private final CategoryService categoryService;
    public CategoryResource(CategoryService categoryService){
        this.categoryService = categoryService;
    }
    @GetMapping
    public ResponseEntity<List<Category>> findAll() {
        List<Category> categories = categoryService.findAll();
        return ResponseEntity.ok().body(categories);
    }
    @GetMapping(value  = "/{Id}")
    public ResponseEntity<Category> findById(@PathVariable Long Id){
        Category category = categoryService.findById(Id);
        return ResponseEntity.ok().body(category);
    }
}
