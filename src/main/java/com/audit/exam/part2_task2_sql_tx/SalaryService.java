package com.audit.exam.part2_task2_sql_tx;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.math.BigDecimal;

/**
 * Bài 2.2: Xử lý Transaction
 *
 * Câu hỏi:
 * Nếu bước writeAuditLog() ném ra IOException (Checked Exception),
 * tiền của fromEmpId có bị trừ mất không? Giải thích ngắn gọn và sửa lại code cho đúng.
 *
 * Trả lời của bạn:
 * ...
 */
@Service
public class SalaryService {

    private final EmployeeRepository employeeRepository;

    public SalaryService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public void transferSalary(Long fromEmpId, Long toEmpId, BigDecimal amount) throws IOException {
        Employee fromEmp = employeeRepository.findById(fromEmpId)
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));
        Employee toEmp = employeeRepository.findById(toEmpId)
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        fromEmp.setSalary(fromEmp.getSalary().subtract(amount));
        employeeRepository.save(fromEmp);

        // Giả sử bước ghi log ra file gặp sự cố
        writeAuditLog(fromEmpId, toEmpId, amount);

        toEmp.setSalary(toEmp.getSalary().add(amount));
        employeeRepository.save(toEmp);
    }

    private void writeAuditLog(Long fromEmpId, Long toEmpId, BigDecimal amount) throws IOException {
        throw new IOException("Disk full - cannot write audit log");
    }
}
