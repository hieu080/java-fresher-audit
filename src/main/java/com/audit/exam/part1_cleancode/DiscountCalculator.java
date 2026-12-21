package com.audit.exam.part1_cleancode;

/**
 * Câu 10:
 * 1. Chỉ ra ít nhất 3 điểm vi phạm Clean Code trong file PART1_THEORY_ANSWERS.md.
 * 2. Refactor lại đoạn code dưới đây cho sạch, rõ nghĩa và dễ bảo trì hơn.
 */
public class DiscountCalculator {

    public double calc(int t, double p) {
        if (t == 1) {
            return p * 0.9;
        } else {
            if (t == 2) {
                return p * 0.8;
            } else {
                return p;
            }
        }
    }
}
