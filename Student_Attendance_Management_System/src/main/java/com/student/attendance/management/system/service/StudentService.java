package com.student.attendance.management.system.service;

import com.student.attendance.management.system.entity.Student;
import com.student.attendance.management.system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // ==============================
    // Add or Update Student
    // ==============================
    public Student saveOrUpdateStudent(Student student) {

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }

        if (student.getRegisterNumber() == null || student.getRegisterNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Register number cannot be empty");
        }

        return studentRepository.save(student);
    }

    // ==============================
    // Delete Student
    // ==============================
    public void deleteStudent(Long id) {

        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with ID: " + id);
        }

        studentRepository.deleteById(id);
    }

    // ==============================
    // Get Student by ID  ✅ IMPORTANT
    // ==============================
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // ==============================
    // View All Students
    // ==============================
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ==============================
    // Search by Register Number
    // ==============================
    public Optional<Student> getStudentByRegisterNumber(String regNo) {
        return studentRepository.findByRegisterNumber(regNo);
    }

    // ==============================
    // Search by Name
    // ==============================
    public List<Student> searchStudentsByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
}