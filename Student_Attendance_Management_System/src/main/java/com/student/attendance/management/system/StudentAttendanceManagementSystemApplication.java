package com.student.attendance.management.system;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import com.student.attendance.management.system.UI.LoginFrame;
import java.awt.EventQueue;

@SpringBootApplication
public class StudentAttendanceManagementSystemApplication {

	public static void main(String[] args) {
		// Use SpringApplicationBuilder to set headless to FALSE
		ConfigurableApplicationContext context = new SpringApplicationBuilder(StudentAttendanceManagementSystemApplication.class)
				.headless(false)
				.run(args);

		// Launch the first GUI window (LoginFrame) using the Event Dispatch Thread
		EventQueue.invokeLater(() -> {
			LoginFrame loginFrame = context.getBean(LoginFrame.class);
			loginFrame.setVisible(true);
		});
	}
}