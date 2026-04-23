package com.example.E_commerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.E_commerce.model.Category;
import com.example.E_commerce.repository.CategoryRepository;


@CrossOrigin
@RestController
@RequestMapping("/api/categories")

public class CategoryController {
    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // GET - ดึงข้อมูลหมวดหมู่ทั้งหมด (READ)
    @GetMapping
    public List<Category> getAll(){
        return categoryRepository.findAll();
    }
    // GET - ดึงข้อมูลหมวดหมู่ตาม ID (READ)
    @GetMapping("/{id}")
    public Category getById(@PathVariable Long id) {
        // หาไม่เจอส่ง null กลับไป
        return categoryRepository.findById(id).orElse(null);
    }
    
    // POST - สร้างหมวดหมู่ใหม่ (CREATE)
    @PostMapping
    public Category create(@RequestBody Category category){
        // รับก้อนมาเเล้วส่งให้่พ่อครัว
        return categoryRepository.save(category);
    }
    // PUT - อัพเดตข้อมูลหมวดหมู่ (UPDATE)
    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Category newCategory){
        // 1. เอาของเก่่าออกมาก่อน
        Category oldCategory = categoryRepository.findById(id).get(); //เอาของเก่า
        // 2. เอาของใหม่ไปใส่ในของเก่า
        oldCategory.setName(newCategory.getName());
        oldCategory.setDescription(newCategory.getDescription());
        oldCategory.setPrice(newCategory.getPrice());
        oldCategory.setImageUrl(newCategory.getImageUrl());
        // 3. ส่งของเก่าที่อัพเดตแล้วไปให้พ่อครัว
        return categoryRepository.save(oldCategory);
    }
    // DELETE - ลบหมวดหมู่ (DELETE)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        categoryRepository.deleteById(id);
    }
}
