package com.example.E_commerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.E_commerce.model.Product;
import com.example.E_commerce.repository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@CrossOrigin
@RestController
@RequestMapping("/api/products")

public class ProductController {
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;

    }

    // GET - ดึงข้อมูลสินค้าทั้งหมด (READ)
    @GetMapping
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // GET - ดึงข้อมูลสินค้าตาม ID (READ)
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        // หาของไม่เจอ ส่ง null กลับไป
        return productRepository.findById(id).orElse(null);
    }
    
    // POST - สร้างสินค้าใหม่ (CREATE)
    @PostMapping 
    public Product create(@RequestBody Product product) {
        // รับก้อนมาเเล้วส่งให้่พ่อครัว
        return productRepository.save(product);
    }

    // PUT - อัพเดตข้อมูลสินค้า (UPDATE)
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product newProduct) {
        // 1.เอาของเก่่าออกมาก่อน
        Product oldProduct = productRepository.findById(id).get(); //เอาของเก่ามาเก็บไว้ในตัวแปร oldproduct

        // 2.เอาของใหม่ไปใส่ในของเก่า
        oldProduct.setName(newProduct.getName());
        oldProduct.setDescription(newProduct.getDescription());
        oldProduct.setPrice(newProduct.getPrice());
        oldProduct.setImageUrl(newProduct.getImageUrl());

        // 3.saveกลับไป database
        return productRepository.save(oldProduct);
    }

    // DELETE - ลบสินค้า (DELETE)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }

    
}