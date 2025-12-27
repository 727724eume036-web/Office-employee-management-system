package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping
public class DailyAttendanceSummaryController {
    
    @Autowired
    private DailyAttendanceSummaryService service;
    
    @PostMapping("/summary")
    public void method() {}
    
    @PostMapping("/daily-summary/create")
    public DailyAttendanceSummary createDailySummary(@RequestBody DailyAttendanceSummary summary) {
        return service.save(summary);
    }
    
    @GetMapping("/daily-summary/employee/{id}")
    public Page<DailyAttendanceSummary> getDailySummaryByEmployeeId(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "date") String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return service.getByEmployeeId(id, pageable);
    }
    
    @GetMapping("/daily-summary/employee/code/{empCode}")
    public Page<DailyAttendanceSummary> getDailySummaryByEmpCode(
            @PathVariable String empCode,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "date") String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        if (startDate != null && endDate != null) {
            return service.getByEmpCodeAndDateRange(empCode, LocalDate.parse(startDate), LocalDate.parse(endDate), pageable);
        }
        return service.getByEmpCode(empCode, pageable);
    }
}