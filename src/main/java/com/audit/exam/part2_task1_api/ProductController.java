package com.audit.exam.part2_task1_api;

import com.audit.exam.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * Bài 1: Đoạn code dưới đây đang vi phạm nhiều nguyên tắc thiết kế API và kiến trúc.
 * 1. Liệt kê ít nhất 4 vấn đề vào file ISSUES.md.
 * 2. Refactor lại theo chuẩn RESTful và phân tầng Controller -> Service -> Repository.
 */
@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductResponse> addProduct(@RequestBody @Valid ProductRequest request) {
        return new ApiResponse<>(1000,productService.addProduct(request), "Tao Product moi thanh cong" );
    }
}
