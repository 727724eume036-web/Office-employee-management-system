package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {
    
    @Autowired
    private AttendanceLogRepository repository;
    
    @Override
    public AttendanceLog save(AttendanceLog attendanceLog) {
        return repository.save(attendanceLog);
    }
    
    @Override
    public Optional<AttendanceLog> findById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public AttendanceLog update(Long id, AttendanceLog attendanceLog) {
        attendanceLog.setId(id);
        return repository.save(attendanceLog);
    }
    
    @Override
    public List<AttendanceLog> findAll() {
        return repository.findAll();
    }
}