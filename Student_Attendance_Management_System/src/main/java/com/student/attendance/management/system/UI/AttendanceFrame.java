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
import java.util.ArrayList;
import java.util.List;

@Component
public class AttendanceFrame extends JFrame {

    @Autowired private StudentService studentService;
    @Autowired private AttendanceService attendanceService;

    private JTable attendanceTable;
    private DefaultTableModel tableModel;
    private JTextField txtDate;

    public AttendanceFrame() {
        setTitle("Mark Student Attendance");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        // Top Panel: Date Selection (Supports current and previous days)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPanel.setBorder(BorderFactory.createTitledBorder("Attendance Date"));
        txtDate = new JTextField(LocalDate.now().toString(), 10);
        topPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        topPanel.add(txtDate);
        add(topPanel, BorderLayout.NORTH);

        // Table Setup
        String[] columns = {"ID", "Name", "Reg Number", "Present"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int col) { return col == 3 ? Boolean.class : Object.class; }
            @Override
            public boolean isCellEditable(int row, int col) { return col == 3; }
        };
        attendanceTable = new JTable(tableModel);
        add(new JScrollPane(attendanceTable), BorderLayout.CENTER);

        // Bottom Panel: Buttons with Back Navigation
        JPanel bottomPanel = new JPanel();
        JButton btnLoad = new JButton("Load Students");
        JButton btnSave = new JButton("Save Attendance");
        JButton btnBack = new JButton("← Back to Dashboard");

        bottomPanel.add(btnLoad);
        bottomPanel.add(btnSave);
        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);

        btnLoad.addActionListener(e -> loadStudentData());
        btnSave.addActionListener(e -> saveAttendanceData());
        btnBack.addActionListener(e -> this.setVisible(false));
    }

    private void loadStudentData() {
        tableModel.setRowCount(0);
        List<Student> students = studentService.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getRegisterNumber(), false});
        }
    }

    private void saveAttendanceData() {
        try {
            LocalDate selectedDate = LocalDate.parse(txtDate.getText().trim());
            List<AttendanceRecord> records = new ArrayList<>();

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                Long studentId = (Long) tableModel.getValueAt(i, 0);
                boolean isPresent = (boolean) tableModel.getValueAt(i, 3);
                Student student = studentService.getStudentById(studentId);

                if (student != null) {
                    AttendanceRecord record = new AttendanceRecord();
                    record.setDate(selectedDate);
                    record.setPresent(isPresent);
                    record.setStudent(student);
                    records.add(record);
                }
            }
            attendanceService.saveAttendanceList(records);
            JOptionPane.showMessageDialog(this, "Attendance saved for " + selectedDate);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Date Format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}