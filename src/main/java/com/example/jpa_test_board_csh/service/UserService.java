package com.example.jpa_test_board_csh.service;

import com.example.jpa_test_board_csh.entity.User;
import com.example.jpa_test_board_csh.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User save(User user) {
        return userRepository.save(user);
    }

    public User findByUserId(String userId) {
        return userRepository.findByUserId(userId);
    }

    @Transactional
    public User update(User user) {
        User u = userRepository.findByUserId(user.getUserId());
        u.setEmail(user.getEmail());
        u.setPassword(user.getPassword());
        return u;
    }
}
