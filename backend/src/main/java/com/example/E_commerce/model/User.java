package com.example.E_commerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ข้อมูลที่เราอยากเก็บ
    private String username;
    private String email;
    private String password; 

    // Constructor  ต้องมี constructor เปล่าๆด้วย เพื่อให้ ระบบ run ได้
    public User() {}

    // ไว้สร้าง ผู้ใช้ใหม่
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;


    }
    // Getter and Setter
    // เนื่องจากตัวแปรด้านบนล็อคไว้เป็น private เราจึงต้องสร้างประตูลับเพื่อให้คนอื่นเข้าถึงได้ Getter(อ่าน) และ Setter(แก้ไขค่า)
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;

    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getPassword(){
        return password;

    }
    public void setPassword(String password){
        this.password = password;
    }

    
}
