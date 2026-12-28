package com.audit.exam.part2_task1_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * Bài 1: Đoạn code dưới đây đang vi phạm một số nguyên tắc thiết kế API và kiến trúc.
 * 1. Liệt kê ít nhất 3 vấn đề vào file ISSUES.md.
 * 2. Refactor lại theo chuẩn RESTful và phân tầng Controller -> Service -> Repository.
 */
@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @PostMapping("/create")
    public Book createBook(@RequestBody Book book) {
        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            return null;
        }
        return bookRepository.save(book);
    }
}
