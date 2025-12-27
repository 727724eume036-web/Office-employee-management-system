package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
public class AttendanceLogController {
    
    @Autowired
    private AttendanceLogService attendanceLogService;
    
    @PostMapping("/attendancelogs")
    public ResponseEntity<AttendanceLog> addAttendanceLog(@RequestBody AttendanceLog attendanceLog) {
        AttendanceLog saved = attendanceLogService.save(attendanceLog);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PutMapping("/attendancelogs/{id}")
    public AttendanceLog updateAttendanceLog(@PathVariable Long id, @RequestBody AttendanceLog attendanceLog) {
        return attendanceLogService.update(id, attendanceLog);
    }
    
    @GetMapping("/attendancelogs")
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogService.findAll();
    }
}