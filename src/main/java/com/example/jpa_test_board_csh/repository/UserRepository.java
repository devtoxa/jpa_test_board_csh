package com.example.jpa_test_board_csh.repository;

import com.example.jpa_test_board_csh.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUserId(String userId);
}
