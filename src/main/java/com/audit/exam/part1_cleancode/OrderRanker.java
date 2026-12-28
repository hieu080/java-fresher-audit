package com.audit.exam.part1_cleancode;

/**
 * Câu 10:
 * 1. Chỉ ra ít nhất 3 điểm chưa tốt về Clean Code trong file PART1_THEORY_ANSWERS.md.
 * 2. Viết lại hàm dưới đây cho sạch, rõ nghĩa và dễ đọc hơn.
 */
public class OrderRanker {
    private static final String gold = "GOLD";
    private static final String silver = "SILVER";
    private static final String bronze = "BRONZE";
    private static final String normal = "NORMAL";

    public String rankOrder(int qty, boolean status) {
        if (!status){
            return normal;
        }
        if (qty >= 100){
            return gold;
        }
        if (qty >= 50){
            return silver;
        }
        return bronze;
    }
}
