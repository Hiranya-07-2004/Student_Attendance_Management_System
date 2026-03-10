package com.student.attendance.management.system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.student.attendance.management.system.repository")
public class DatabaseConfig {
    // Basic Spring Boot setup doesn't require extra beans here
    // as long as application.properties is configured.
}