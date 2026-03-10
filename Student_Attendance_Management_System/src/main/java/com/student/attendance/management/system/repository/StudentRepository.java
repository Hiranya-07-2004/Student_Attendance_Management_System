package com.student.attendance.management.system.repository;

import com.student.attendance.management.system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Module 5: Search - Find a student by their unique Register Number
    Optional<Student> findByRegisterNumber(String registerNumber);

    // Module 5: Search - Find students by Name (supports partial matches)
    List<Student> findByNameContainingIgnoreCase(String name);

    // Useful for Module 3: Loading students for a specific department to mark attendance
    List<Student> findByDepartment(String department);
}