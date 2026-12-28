package com.audit.exam.part2_task1_api;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponse createdBook(BookRequest request){
        if (request.price() == null || request.price().compareTo(BigDecimal.ZERO) < 0){
            throw new BookPriceBlank("Price not blank");
        }
        Book book = new Book();
        book.setAuthorName(request.authorName());
        book.setPrice(request.price());
        book.setTitle(request.title());
        book.setAvailable(request.available());

        Book saved = bookRepository.save(book);

        return new BookResponse(saved.getId(), saved.getAuthorName(),saved.getTitle(),saved.getPrice(),saved.isAvailable());
    }
    public BookResponse getBookById(Long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found"));

        return new BookResponse(book.getId(), book.getAuthorName(),book.getTitle(),book.getPrice(),book.isAvailable());
    }
}
