package com.audit.exam.part1_cleancode;

/**
 * Câu 10:
 * 1. Chỉ ra ít nhất 3 điểm vi phạm Clean Code trong file PART1_THEORY_ANSWERS.md.
 * 2. Refactor lại đoạn code dưới đây cho sạch, rõ nghĩa và dễ bảo trì hơn.
 */
public class OrderValidator {

    public boolean checkOrderValidator(String orders, String type, double amount) {
        try {
            if (orders == null || orders.trim().isEmpty()){
                return false;
            }
            if (type == null || type.trim().isEmpty()){
                return false;
            }
            if ("VIP".equals(type) && amount >= 100000){
                return true;
            }
            if (!"VIP".equals(type) && amount >= 200000){
                return true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }
}
