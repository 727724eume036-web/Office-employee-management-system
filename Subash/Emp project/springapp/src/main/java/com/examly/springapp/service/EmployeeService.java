package com.examly.springapp.service;

import com.examly.springapp.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    Employee save(Employee employee);
    Optional<Employee> findById(Long id);
    Employee update(Long id, Employee employee);
    List<Employee> findAll();
}