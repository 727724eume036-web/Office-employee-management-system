package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

public interface DailyAttendanceSummaryService {
    Page<DailyAttendanceSummary> getByEmployeeId(Long employeeId, Pageable pageable);
    Page<DailyAttendanceSummary> getByEmpCode(String empCode, Pageable pageable);
    Page<DailyAttendanceSummary> getByEmpCodeAndDateRange(String empCode, LocalDate startDate, LocalDate endDate, Pageable pageable);
    DailyAttendanceSummary save(DailyAttendanceSummary summary);
}