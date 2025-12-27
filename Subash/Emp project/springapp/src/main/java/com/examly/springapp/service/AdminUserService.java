package com.examly.springapp.service;

import com.examly.springapp.model.AdminUser;
import java.util.List;
import java.util.Optional;

public interface AdminUserService {
    AdminUser save(AdminUser adminUser);
    Optional<AdminUser> findById(Long id);
    AdminUser update(Long id, AdminUser adminUser);
    List<AdminUser> findAll();
}