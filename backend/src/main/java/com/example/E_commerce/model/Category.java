package com.example.E_commerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    // ข้อมูลที่เราอยากเก็บ
    private String name;
    private String description;
    private double price;
    private String imageUrl;

    // Constructor  ต้องมี constructor เปล่าๆด้วย เพื่อให้ ระบบ run ได้
    public Category(){}

    // ไว้สร้าง หมวดหมู่ใหม่
    public Category(String name, String description, double price, String imageUrl) {
        this.name =name;
        this.description =description;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    // Getter and Setter
    // เนื่องจากตัวแปรด้านบนล็อคไว้เป็น private เราจึงต้องสร้างประตูลับเพื่อให้คนอื่นเข้าถึงได้ Getter(อ่าน) และ Setter(แก้ไขค่า)
    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id =id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public String getImageUrl(){
        return imageUrl;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }
    
}
