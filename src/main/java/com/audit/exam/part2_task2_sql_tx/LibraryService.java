package com.audit.exam.part2_task2_sql_tx;

import com.audit.exam.part2_task1_api.Book;
import com.audit.exam.part2_task1_api.BookNotFoundException;
import com.audit.exam.part2_task1_api.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Bài 2.2: Đọc & Sửa Bug
 *
 * Hàm borrowBook() bên dưới đang có 2 lỗi khiến dữ liệu có thể bị sai:
 *   1. Không kiểm tra sách có đang rảnh (available == true) hay đã có người mượn rồi.
 *   2. Khi recordBorrowHistory() ném RuntimeException lại bị try-catch nuốt mất nên @Transactional không rollback.
 *
 * Yêu cầu:
 * - Giải thích ngắn gọn hậu quả của 2 lỗi trên ngay tại đây:
 *   ...
 * - Sửa lại code hàm borrowBook() cho đúng.
 */
@Service
public class LibraryService {

    private static final Logger log = LoggerFactory.getLogger(LibraryService.class);

    private final BookRepository bookRepository;

    public LibraryService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    public void borrowBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not found: " + bookId));

        book.setAvailable(false);
        bookRepository.save(book);

        try {
            recordBorrowHistory(bookId);
        } catch (RuntimeException ex) {
            log.error("Failed to record borrow history for book {}", bookId, ex);
        }
    }

    private void recordBorrowHistory(Long bookId) {
        throw new RuntimeException("History service is down");
    }
}
