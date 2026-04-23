package com.example.E_commerce.controller;

import java.util.List;

import com.example.E_commerce.model.User;
//import org.apache.catalina.User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.E_commerce.repository.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@CrossOrigin
@RestController
@RequestMapping("/api/users")

public class UserController {

    private final UserRepository userRepository;
    public UserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    // GET - ดึงข้อมูลผู้ใช้ทั้งหมด (READ)
    @GetMapping
    public List<User> getAll(){
        return userRepository.findAll();
    }
    // GET - ดึงข้อมูลผู้ใช้ตาม ID (READ)
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        // หาของไม่เจอ ส่ง null กลับไป
        return userRepository.findById(id).orElse(null);
    }
    
    // POST - สร้างผู้ใช้ใหม่ (CREATE)
    @PostMapping
    public User create(@RequestBody User user) {
        return userRepository.save(user);
    }
    
    // PUT - อัพเดตข้อมูลผู้ใช้ (UPDATE)
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User newUser) {
        // 1.เอาของเก่่าออกมาก่อน
        User oldUser = userRepository.findById(id).get(); //เอาของเก่ามาเก็บไว้ในตัวแปร oldproduct

        // 2.เอาของใหม่ไปใส่ในของเก่า
       oldUser.setUsername(newUser.getUsername());
       oldUser.setEmail(newUser.getEmail());
       oldUser.setPassword(newUser.getPassword());
       
       // 3.ส่งของเก่าที่อัพเดตแล้วไปให้พ่อครัว
       return userRepository.save(oldUser);
    }
    // DELETE - ลบผู้ใช้ (DELETE)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userRepository.deleteById(id);
    }
}