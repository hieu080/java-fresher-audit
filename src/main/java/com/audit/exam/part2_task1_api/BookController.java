package com.audit.exam.part2_task1_api;

import com.audit.exam.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * Bài 1: Đoạn code dưới đây đang vi phạm một số nguyên tắc thiết kế API và kiến trúc.
 * 1. Liệt kê ít nhất 3 vấn đề vào file ISSUES.md.
 * 2. Refactor lại theo chuẩn RESTful và phân tầng Controller -> Service -> Repository.
 */
@RestController
@RequestMapping("api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<BookResponse> createBook(@RequestBody @Valid BookRequest request) {
        return new ApiResponse<>(201, bookService.createdBook(request),"Tao moi thanh cong");
    }
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ApiResponse<BookResponse> getBookById(@PathVariable Long id){
        return new ApiResponse<>(200,bookService.getBookById(id), "Lay du lieu thanh cong");
    }
}
