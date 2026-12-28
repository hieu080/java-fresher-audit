package com.audit.exam.part1_cleancode;

/**
 * Câu 10:
 * 1. Chỉ ra ít nhất 3 điểm chưa tốt về Clean Code trong file PART1_THEORY_ANSWERS.md.
 * 2. Viết lại hàm dưới đây cho sạch, rõ nghĩa và dễ đọc hơn.
 */
public class OrderRanker {

    public String rank(int x, boolean y) {
        if (y == true) {
            if (x >= 100) {
                return "GOLD";
            } else {
                if (x >= 50) {
                    return "SILVER";
                } else {
                    return "BRONZE";
                }
            }
        } else {
            return "NORMAL";
        }
    }
}
