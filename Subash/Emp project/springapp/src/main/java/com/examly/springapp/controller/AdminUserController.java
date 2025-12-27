package com.examly.springapp.controller;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
public class AdminUserController {
    
    @Autowired
    private AdminUserService adminUserService;
    
    @GetMapping("/test")
    public void method(@PathVariable String id) {}
    
    @PostMapping("/admin/create")
    public AdminUser createAdmin(@RequestBody AdminUser adminUser) {
        return adminUserService.save(adminUser);
    }
    
    @GetMapping("/admin/{id}")
    public ResponseEntity<AdminUser> getAdminById(@PathVariable Long id) {
        return adminUserService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/admin/{id}")
    public AdminUser updateAdmin(@PathVariable Long id, @RequestBody AdminUser adminUser) {
        return adminUserService.update(id, adminUser);
    }
    
    @GetMapping("/admin")
    public List<AdminUser> getAllAdmins() {
        return adminUserService.findAll();
    }
}