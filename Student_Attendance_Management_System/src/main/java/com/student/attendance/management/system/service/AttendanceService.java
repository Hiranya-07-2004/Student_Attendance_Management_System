package com.student.attendance.management.system.service;

import com.student.attendance.management.system.entity.AttendanceRecord;
import com.student.attendance.management.system.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    // Fixed to prevent duplicate entries for the same day
    public void saveAttendanceList(List<AttendanceRecord> records) {
        for (AttendanceRecord newRecord : records) {
            attendanceRepository.findByStudentAndDate(newRecord.getStudent(), newRecord.getDate())
                    .ifPresentOrElse(
                            existing -> {
                                existing.setPresent(newRecord.isPresent());
                                attendanceRepository.save(existing);
                            },
                            () -> attendanceRepository.save(newRecord)
                    );
        }
    }

    public List<AttendanceRecord> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }

    public List<AttendanceRecord> getAttendanceByStudent(Long studentId) {
        return attendanceRepository.findByStudent_Id(studentId);
    }

    public double calculateMonthlyAttendance(Long studentId, int month, int year) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        List<AttendanceRecord> records = attendanceRepository.findByStudent_IdAndDateBetween(studentId, startDate, endDate);
        if (records.isEmpty()) return 0.0;
        long presentCount = records.stream().filter(AttendanceRecord::isPresent).count();
        return (presentCount * 100.0) / records.size();
    }
}