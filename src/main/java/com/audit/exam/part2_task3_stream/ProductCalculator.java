package com.audit.exam.part2_task3_stream;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import static java.util.stream.Collectors.toList;

/**
 * Bài 3.1: Java 8 Stream API
 */
public class ProductCalculator {

    /**
     * Lọc ra các sản phẩm có active == true và price > 0,
     * trả về danh sách tên sản phẩm viết IN HOA (List<String>).
     * Yêu cầu: Xử lý an toàn nếu danh sách null/rỗng hoặc phần tử/name/price bị null.
     */
    public List<String> getActiveProductNamesUpperCase(List<ProductItem> products) {
        // TODO: Implement using Java 8 Stream API
        if (products.isEmpty() || products == null){
            return List.of();
        }
        return Collections.singletonList(products.stream()
                .filter(Objects::nonNull)
                .filter(productItem -> productItem.isActive() == true)
                .filter(productItem -> productItem.getPrice().compareTo(new BigDecimal(String.valueOf(BigDecimal.ZERO))) > 0)
                .toString());
    }
}
