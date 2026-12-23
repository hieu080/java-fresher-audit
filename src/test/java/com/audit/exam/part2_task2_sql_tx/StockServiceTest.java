package com.audit.exam.part2_task2_sql_tx;

import com.audit.exam.part2_task1_api.ProductRepository;
import com.audit.exam.part2_task1_api.ProductRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Bài 3.2: Unit Test với JUnit 5 + Mockito (Nhẹ nhàng)
 *
 * Yêu cầu:
 * Hoàn thiện test case bên dưới cho hàm stockService.getProductOrThrow(productId)
 * trong trường hợp không tìm thấy sản phẩm:
 * 1. Mock productRepository.findById(productId) trả về Optional.empty()
 * 2. Kiểm tra hàm ném ra ProductNotFoundException bằng assertThrows(...)
 */
@ExtendWith(MockitoExtension.class)
class StockServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private StockService stockService;

    @Test
    void getProductOrThrow_whenNotFound_shouldThrowException() {
        Long productId = 99L;
        when(productRepository.findById(productId)).thenReturn(Optional.of(null));
        // TODO: 1. Given - mock findById trả về Optional.empty()
        ProductRequest request = new ProductRequest("SKU001","IPhone 18",null,null);
        // TODO: 2. When & Then - gọi stockService.getProductOrThrow(productId) và assertThrows ProductNotFoundException
        assertThrows(ProductNotFoundException.class, () -> stockService.getProductOrThrow(productId));
        verify(productRepository, never()).save(any());

    }
}
