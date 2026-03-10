package com.student.attendance.management.system.UI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.swing.*;
import java.awt.*;

@Component
public class MainDashboardFrame extends JFrame {

    @Autowired private StudentManagementFrame studentManagementFrame;
    @Autowired private AttendanceFrame attendanceFrame;
    @Autowired private ReportFrame reportFrame;

    public MainDashboardFrame() {
        setTitle("Dashboard - Student Attendance System");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));

        JButton btnStudent = new JButton("Student Management");
        JButton btnAttendance = new JButton("Attendance Marking");
        JButton btnReport = new JButton("Attendance Reports");
        JButton btnLogout = new JButton("Logout");

        add(new JLabel("Welcome to CivicPulseHub Attendance System", SwingConstants.CENTER));
        add(btnStudent); add(btnAttendance); add(btnReport); add(btnLogout);

        btnStudent.addActionListener(e -> openFrame(studentManagementFrame));
        btnAttendance.addActionListener(e -> openFrame(attendanceFrame));
        btnReport.addActionListener(e -> openFrame(reportFrame));

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?");
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    private void openFrame(JFrame frame) {
        frame.setVisible(true);
        frame.toFront();
        frame.requestFocus();
    }
}