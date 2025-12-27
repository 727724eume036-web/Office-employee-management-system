package com.examly.springapp.service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AdminUserServiceImpl implements AdminUserService {
    
    @Autowired
    private AdminUserRepository repository;
    
    @Override
    public AdminUser save(AdminUser adminUser) {
        return repository.save(adminUser);
    }
    
    @Override
    public Optional<AdminUser> findById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public AdminUser update(Long id, AdminUser adminUser) {
        adminUser.setId(id);
        return repository.save(adminUser);
    }
    
    @Override
    public List<AdminUser> findAll() {
        return repository.findAll();
    }
}