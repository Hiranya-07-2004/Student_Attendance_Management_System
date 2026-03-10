package com.student.attendance.management.system.UI;

import com.student.attendance.management.system.entity.Student;
import com.student.attendance.management.system.service.StudentService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

@Component
public class StudentManagementFrame extends JFrame {

    @Autowired
    private StudentService studentService;

    private JTextField txtName, txtRegNo, txtDept, txtContact, txtId;
    private JComboBox<String> comboMode;
    private JButton btnAction;
    private DefaultTableModel tableModel;
    private JTable studentTable;

    public StudentManagementFrame() {
        setTitle("Student Management System");
        setSize(950, 600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        // Top Operation Panel
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Select Operation:"));
        comboMode = new JComboBox<>(new String[]{"Add New Student", "Update Student", "Delete Student"});
        topPanel.add(comboMode);
        add(topPanel, BorderLayout.NORTH);

        // Input Panel (West)
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));

        inputPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField(); txtId.setEditable(false); inputPanel.add(txtId);

        inputPanel.add(new JLabel("Full Name:"));
        txtName = new JTextField(); inputPanel.add(txtName);

        inputPanel.add(new JLabel("Reg Number:"));
        txtRegNo = new JTextField(); inputPanel.add(txtRegNo);

        inputPanel.add(new JLabel("Department:"));
        txtDept = new JTextField(); inputPanel.add(txtDept);

        inputPanel.add(new JLabel("Contact:"));
        txtContact = new JTextField(); inputPanel.add(txtContact);

        btnAction = new JButton("Execute Action");
        inputPanel.add(new JLabel("")); inputPanel.add(btnAction);
        add(inputPanel, BorderLayout.WEST);

        // Table Panel (Center)
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Reg No", "Dept", "Contact"}, 0);
        studentTable = new JTable(tableModel);
        add(new JScrollPane(studentTable), BorderLayout.CENTER);

        // Navigation Footer (South)
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnBack = new JButton("← Back to Dashboard");
        btnBack.addActionListener(e -> this.setVisible(false));
        footerPanel.add(btnBack);
        add(footerPanel, BorderLayout.SOUTH);

        // Listeners
        comboMode.addActionListener(e -> updateUIForMode());
        btnAction.addActionListener(e -> performSelectedAction());
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && studentTable.getSelectedRow() != -1) loadSelectedRow();
        });
    }

    @PostConstruct
    public void init() {
        refreshTable();
        updateUIForMode();
    }

    private void updateUIForMode() {
        String mode = (String) comboMode.getSelectedItem();
        btnAction.setText(mode);
        if ("Add New Student".equals(mode)) { clearFields(); txtId.setText("AUTO-GEN"); }
    }

    private void performSelectedAction() {
        String mode = (String) comboMode.getSelectedItem();
        try {
            if ("Add New Student".equals(mode) || "Update Student".equals(mode)) {
                Student s = new Student();
                if ("Update Student".equals(mode)) s.setId(Long.parseLong(txtId.getText()));
                s.setName(txtName.getText());
                s.setRegisterNumber(txtRegNo.getText());
                s.setDepartment(txtDept.getText());
                s.setContactNumber(txtContact.getText());
                studentService.saveOrUpdateStudent(s);
            } else if ("Delete Student".equals(mode)) {
                studentService.deleteStudent(Long.parseLong(txtId.getText()));
            }
            refreshTable(); clearFields();
            JOptionPane.showMessageDialog(this, "Operation Successful!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Student> students = studentService.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getRegisterNumber(), s.getDepartment(), s.getContactNumber()});
        }
    }

    private void loadSelectedRow() {
        int row = studentTable.getSelectedRow();
        txtId.setText(tableModel.getValueAt(row, 0).toString());
        txtName.setText(tableModel.getValueAt(row, 1).toString());
        txtRegNo.setText(tableModel.getValueAt(row, 2).toString());
        txtDept.setText(tableModel.getValueAt(row, 3).toString());
        txtContact.setText(tableModel.getValueAt(row, 4).toString());
    }

    private void clearFields() {
        txtId.setText(""); txtName.setText(""); txtRegNo.setText(""); txtDept.setText(""); txtContact.setText("");
    }
}