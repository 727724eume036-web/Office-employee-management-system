package com.examly.springapp.service;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    
    @Autowired
    private EmployeeRepository repository;
    
    @Override
    public Employee save(Employee employee) {
        return repository.save(employee);
    }
    
    @Override
    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public Employee update(Long id, Employee employee) {
        employee.setId(id);
        return repository.save(employee);
    }
    
    @Override
    public List<Employee> findAll() {
        return repository.findAll();
    }
}