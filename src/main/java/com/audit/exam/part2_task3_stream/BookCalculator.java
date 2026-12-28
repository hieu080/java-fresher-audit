package com.audit.exam.part2_task3_stream;
import java.util.List;
import java.util.Objects;

/**
 * Bài 3: Java 8 Stream API
 */
public class BookCalculator {

    /**
     * Lọc ra các cuốn sách có available == true và trả về danh sách tên sách (List<String>).
     * Yêu cầu: Xử lý an toàn nếu danh sách null/rỗng hoặc có phần tử/title bị null.
     */
    public List<String> getAvailableBookTitles(List<BookItem> books) {
        // TODO: Implement using Java 8 Stream API

        if (books == null){
            return List.of();
        }
        return books.stream()
                .filter(Objects::nonNull)
                .filter(BookItem::isAvailable)
                .map(BookItem::getTitle)
                .filter(Objects::nonNull)
                .toList();
    }
}
