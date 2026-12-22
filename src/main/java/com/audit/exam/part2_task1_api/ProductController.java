package com.audit.exam.part2_task1_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

/**
 * Bài 1: Đoạn code dưới đây đang vi phạm nhiều nguyên tắc thiết kế API và kiến trúc.
 * 1. Liệt kê ít nhất 4 vấn đề vào file ISSUES.md.
 * 2. Refactor lại theo chuẩn RESTful và phân tầng Controller -> Service -> Repository.
 */
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            return null;
        }
        if (productRepository.existsBySku(product.getSku())) {
            throw new RuntimeException("SKU da ton tai");
        }
        return productRepository.save(product);
    }
}
