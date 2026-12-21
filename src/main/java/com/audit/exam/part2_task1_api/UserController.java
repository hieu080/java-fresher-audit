package com.audit.exam.part2_task1_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Bài 1: Đoạn code dưới đây đang vi phạm nhiều nguyên tắc thiết kế API và kiến trúc.
 * 1. Liệt kê ít nhất 4 vấn đề vào file ISSUES.md.
 * 2. Refactor lại theo chuẩn RESTful và phân tầng Controller -> Service -> Repository.
 */
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            return null;
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email da ton tai");
        }
        return userRepository.save(user);
    }
}
