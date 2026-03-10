package com.student.attendance.management.system.UI;

import com.student.attendance.management.system.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.awt.*;
import java.util.regex.Pattern;

@Component
public class LoginFrame extends JFrame {

    @Autowired
    private AuthService authService;

    @Autowired
    private MainDashboardFrame mainDashboardFrame;

    @Autowired
    private StudentReportFrame studentReportFrame;

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JCheckBox chkShowPassword;

    public LoginFrame() {
        setTitle("Attendance System - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Username (Roll No):"), gbc);

        gbc.gridx = 1;
        txtUsername = new JTextField(15);
        add(txtUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        txtPassword.setEchoChar('•');
        add(txtPassword, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        chkShowPassword = new JCheckBox("Show Password");
        add(chkShowPassword, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(70, 130, 180));
        btnLogin.setForeground(Color.WHITE);
        add(btnLogin, gbc);

        chkShowPassword.addActionListener(e -> {
            if (chkShowPassword.isSelected()) txtPassword.setEchoChar((char) 0);
            else txtPassword.setEchoChar('•');
        });

        btnLogin.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (!validatePassword(pass)) return;

        authService.authenticate(user, pass).ifPresentOrElse(
                validUser -> {
                    JOptionPane.showMessageDialog(this, "Welcome, " + validUser.getFullName());
                    this.dispose();

                    // ROLE-BASED REDIRECTION
                    if ("STUDENT".equalsIgnoreCase(validUser.getRole())) {
                        studentReportFrame.loadStudentData(validUser.getUsername()); // Pass Roll No
                        studentReportFrame.setVisible(true);
                    } else {
                        mainDashboardFrame.setVisible(true);
                    }
                },
                () -> JOptionPane.showMessageDialog(this, "Invalid Credentials!", "Login Failed", JOptionPane.ERROR_MESSAGE)
        );
    }

    private boolean validatePassword(String password) {
        if (password.length() < 8) return false;
        if (!Pattern.compile("[0-9]").matcher(password).find()) return false;
        if (!Pattern.compile("[A-Z]").matcher(password).find()) return false;
        if (!Pattern.compile("[!@#$%^&*(),.?\":{}|<>]").matcher(password).find()) return false;
        return true;
    }
}