package com.student.attendance.management.system.UI;

import com.student.attendance.management.system.entity.AttendanceRecord;
import com.student.attendance.management.system.service.AttendanceService;
import com.student.attendance.management.system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

@Component
public class StudentReportFrame extends JFrame {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentService studentService;

    private DefaultTableModel tableModel;
    private JLabel lblSummary;

    public StudentReportFrame() {
        setTitle("My Attendance Report");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Daily Attendance Table
        tableModel = new DefaultTableModel(new String[]{"Date", "Status"}, 0);
        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Footer for Totals and Percentage
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
        lblSummary = new JLabel("Total Presents: 0 | Percentage: 0.00%", SwingConstants.CENTER);
        lblSummary.setFont(new Font("Arial", Font.BOLD, 14));
        lblSummary.setForeground(new Color(0, 102, 204));

        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            this.setVisible(false);
            // Logic to return to Login screen can be added
        });

        bottomPanel.add(lblSummary);
        bottomPanel.add(btnLogout);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void loadStudentData(String rollNumber) {
        studentService.getStudentByRegisterNumber(rollNumber).ifPresentOrElse(student -> {
            List<AttendanceRecord> records = attendanceService.getAttendanceByStudent(student.getId());
            tableModel.setRowCount(0);

            long presentCount = records.stream().filter(AttendanceRecord::isPresent).count();
            double percentage = (records.isEmpty()) ? 0.0 : (presentCount * 100.0) / records.size();

            for (AttendanceRecord r : records) {
                tableModel.addRow(new Object[]{
                        r.getDate(),
                        r.isPresent() ? "Present" : "Absent"
                });
            }

            // Update Summary Display
            lblSummary.setText(String.format("Total Presents: %d/%d | Attendance Percentage: %.2f%%",
                    presentCount, records.size(), percentage));

        }, () -> JOptionPane.showMessageDialog(this, "No records found for Roll No: " + rollNumber));
    }
}