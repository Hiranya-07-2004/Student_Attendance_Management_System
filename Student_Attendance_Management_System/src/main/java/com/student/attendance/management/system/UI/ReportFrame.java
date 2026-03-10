package com.student.attendance.management.system.UI;

import com.student.attendance.management.system.entity.AttendanceRecord;
import com.student.attendance.management.system.entity.Student;
import com.student.attendance.management.system.service.AttendanceService;
import com.student.attendance.management.system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

@Component
public class ReportFrame extends JFrame {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentService studentService;

    public ReportFrame() {
        setTitle("Attendance Reports");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.add("Date-wise Report", createDateWisePanel());
        tabbedPane.add("Student-wise Report", createStudentWisePanel());
        tabbedPane.add("Monthly Percentage", createMonthlyPanel());

        // Navigation Footer: BACK TO DASHBOARD
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("← Back to Dashboard");
        btnBack.addActionListener(e -> this.setVisible(false));
        footerPanel.add(btnBack);

        add(tabbedPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private JPanel createDateWisePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();
        JTextField txtDate = new JTextField(10);
        JButton btnGenerate = new JButton("Generate");

        top.add(new JLabel("Enter Date (YYYY-MM-DD):"));
        top.add(txtDate);
        top.add(btnGenerate);
        panel.add(top, BorderLayout.NORTH);

        DefaultTableModel tableModel = new DefaultTableModel(
                new String[]{"ID", "Student Name", "Reg Number", "Status", "Date"}, 0);
        panel.add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);

        btnGenerate.addActionListener(e -> {
            try {
                // BUG FIX: .trim() handles accidental spaces
                String input = txtDate.getText().trim();
                LocalDate date = LocalDate.parse(input);
                List<AttendanceRecord> records = attendanceService.getAttendanceByDate(date);

                tableModel.setRowCount(0);
                for (AttendanceRecord r : records) {
                    // CRITICAL FIX: Prevent NullPointerException from image_31c986.png
                    String name = (r.getStudent() != null) ? r.getStudent().getName() : "Unknown";
                    String reg = (r.getStudent() != null) ? r.getStudent().getRegisterNumber() : "N/A";

                    tableModel.addRow(new Object[]{
                            r.getId(), name, reg, r.isPresent() ? "Present" : "Absent", r.getDate()
                    });
                }
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Format Error! Use YYYY-MM-DD", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        return panel;
    }

    private JPanel createStudentWisePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = new JPanel();
        JTextField txtInput = new JTextField(12); // Enter Reg Number here
        JButton btnGenerate = new JButton("Generate");

        top.add(new JLabel("Student Reg Number:"));
        top.add(txtInput);
        top.add(btnGenerate);
        panel.add(top, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(new String[]{"Date", "Status"}, 0);
        panel.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);

        btnGenerate.addActionListener(e -> {
            // FIX for image_8ece84.png: Search by Reg Number instead of ID
            String regNo = txtInput.getText().trim();
            Optional<Student> studentOpt = studentService.getStudentByRegisterNumber(regNo);

            if (studentOpt.isPresent()) {
                List<AttendanceRecord> records = attendanceService.getAttendanceByStudent(studentOpt.get().getId());
                model.setRowCount(0);
                for (AttendanceRecord r : records) {
                    model.addRow(new Object[]{r.getDate(), r.isPresent() ? "Present" : "Absent"});
                }
            } else {
                JOptionPane.showMessageDialog(this, "Student with Reg No: " + regNo + " not found!", "Invalid ID", JOptionPane.WARNING_MESSAGE);
            }
        });
        return panel;
    }

    private JPanel createMonthlyPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        JTextField txtReg = new JTextField(10);
        JTextField txtM = new JTextField(5);
        JTextField txtY = new JTextField(5);
        JButton btnCalc = new JButton("Calculate");

        panel.add(new JLabel("Reg No:")); panel.add(txtReg);
        panel.add(new JLabel("Month:")); panel.add(txtM);
        panel.add(new JLabel("Year:")); panel.add(txtY);
        panel.add(btnCalc);

        btnCalc.addActionListener(e -> {
            try {
                String regNo = txtReg.getText().trim();
                Optional<Student> studentOpt = studentService.getStudentByRegisterNumber(regNo);

                if(studentOpt.isPresent()) {
                    double pct = attendanceService.calculateMonthlyAttendance(
                            studentOpt.get().getId(), Integer.parseInt(txtM.getText().trim()), Integer.parseInt(txtY.getText().trim()));
                    JOptionPane.showMessageDialog(this, "Attendance for " + regNo + ": " + String.format("%.2f", pct) + "%");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Reg Number");
                }
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Check Month/Year input"); }
        });
        return panel;
    }
}