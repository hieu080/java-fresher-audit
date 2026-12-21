package com.audit.exam.part2_task1_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Bài 3.2: Unit Test với JUnit 5 + Mockito
 *
 * Yêu cầu:
 * Viết test cho UserService.createUser(...) ở Bài 1 trong trường hợp email đã tồn tại:
 * - Mock UserRepository trả về true khi gọi existsByEmail(...)
 * - Kiểm tra hàm ném ra đúng Exception mong muốn
 * - Kiểm tra userRepository.save(...) KHÔNG được gọi
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // TODO: Khai báo @Mock UserRepository và @InjectMocks UserService

    @Test
    void createUser_whenEmailAlreadyExists_shouldThrowExceptionAndNotSave() {
        // TODO: Implement unit test
    }
}
