package com.student.attendance.management.system.repository;

import com.student.attendance.management.system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // You MUST add this line specifically:
    Optional<User> findByUsername(String username);
}