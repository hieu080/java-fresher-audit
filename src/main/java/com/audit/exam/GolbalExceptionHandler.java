package com.audit.exam;

import com.audit.exam.part2_task1_api.BookNotFoundException;
import com.audit.exam.part2_task1_api.BookPriceBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GolbalExceptionHandler {
    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<Void> handleBookNotFoundException(BookNotFoundException ex){
        return new ApiResponse<>(404, null, ex.getMessage());
    }

    @ExceptionHandler(BookPriceBlank.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Void> handleBookPriceBlank(BookPriceBlank ex){
        return new ApiResponse<>(400, null, ex.getMessage());
    }
}
