package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import java.util.List;
import java.util.Optional;

public interface AttendanceLogService {
    AttendanceLog save(AttendanceLog attendanceLog);
    Optional<AttendanceLog> findById(Long id);
    AttendanceLog update(Long id, AttendanceLog attendanceLog);
    List<AttendanceLog> findAll();
}