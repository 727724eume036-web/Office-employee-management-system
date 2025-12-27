package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {
    
    @Autowired
    private DailyAttendanceSummaryRepository repository;
    
    @Override
    public Page<DailyAttendanceSummary> getByEmployeeId(Long employeeId, Pageable pageable) {
        return repository.findByEmployeeId(employeeId, pageable);
    }
    
    @Override
    public Page<DailyAttendanceSummary> getByEmpCode(String empCode, Pageable pageable) {
        return repository.findByEmpCode(empCode, pageable);
    }
    
    @Override
    public Page<DailyAttendanceSummary> getByEmpCodeAndDateRange(String empCode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        return repository.findByEmpCodeAndDateBetween(empCode, startDate, endDate, pageable);
    }
    
    @Override
    public DailyAttendanceSummary save(DailyAttendanceSummary summary) {
        if (summary.getEmployeeCode() != null && summary.getEmpCode() == null) {
            summary.setEmpCode(summary.getEmployeeCode());
        }
        return repository.save(summary);
    }
}