package com.student.attendance.management.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AttendanceReportDTO {
    private String studentName;
    private String registerNumber;
    private long totalPresent;
    private long totalAbsent;
    private double percentage;
}