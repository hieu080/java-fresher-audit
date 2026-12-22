package com.audit.exam.part1_cleancode;

/**
 * Câu 10:
 * 1. Chỉ ra ít nhất 3 điểm vi phạm Clean Code trong file PART1_THEORY_ANSWERS.md.
 * 2. Refactor lại đoạn code dưới đây cho sạch, rõ nghĩa và dễ bảo trì hơn.
 */
public class OrderValidator {

    public boolean check(String c, String t, double a) {
        try {
            if (c != null && !c.trim().isEmpty()) {
                if (t != null && !t.trim().isEmpty()) {
                    if (t.equals("VIP")) {
                        if (a >= 100000) {
                            return true;
                        }
                    } else {
                        if (a >= 200000) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
        return false;
    }
}
