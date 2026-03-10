package com.student.attendance.management.system.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Student student; // Links to the student in your database

    private LocalDate date;
    private boolean isPresent; // This stores the "tick mark" status
}