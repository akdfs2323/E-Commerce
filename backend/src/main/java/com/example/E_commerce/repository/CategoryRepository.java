package com.example.E_commerce.repository;

//import org.apache.catalina.User;
import com.example.E_commerce.model.Category;

import org.springframework.data.jpa.repository.JpaRepository;

// การประกาศให้ไฟล์นี้เป็น interface และรับมรดกมาจาก JpaRepository
// มันจะแถมคำสั่ง save, findAll, findById, delete ให้เราใช้อัตโนมัติใน Controller
public interface CategoryRepository extends JpaRepository<Category, Long> {
}