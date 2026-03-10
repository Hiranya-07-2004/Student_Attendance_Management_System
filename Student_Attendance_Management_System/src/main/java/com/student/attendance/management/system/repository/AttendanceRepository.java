package com.student.attendance.management.system.repository;

import com.student.attendance.management.system.entity.AttendanceRecord;
import com.student.attendance.management.system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {

    // ==========================================
    // Date-wise Report
    // ==========================================
    // Retrieves all attendance records for a specific day.
    List<AttendanceRecord> findByDate(LocalDate date);

    // ==========================================
    // Student-wise Report (by Student entity)
    // ==========================================
    // Retrieves all historical records for a specific Student object.
    List<AttendanceRecord> findByStudent(Student student);

    // ==========================================
    // Student-wise Report (by Student ID)
    // ==========================================
    // Useful for UI components that only pass the primary key.
    List<AttendanceRecord> findByStudent_Id(Long studentId);

    // ==========================================
    // Check duplicate attendance ✅ CRITICAL FIX
    // ==========================================
    // This method allows the service to check if a student was already
    // marked for the given date, preventing duplicate rows.
    Optional<AttendanceRecord> findByStudentAndDate(Student student, LocalDate date);

    // ==========================================
    // Monthly records for a student
    // ==========================================
    // Used to fetch a range of dates to calculate monthly percentages.
    List<AttendanceRecord> findByStudent_IdAndDateBetween(
            Long studentId,
            LocalDate startDate,
            LocalDate endDate
    );

    // ==========================================
    // Count total present days
    // ==========================================
    // Quick aggregate for student statistics.
    Long countByStudentAndIsPresentTrue(Student student);
}