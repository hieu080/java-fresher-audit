# BÀI TEST AUDIT INTERN LÊN FRESHER – BACKEND JAVA

- **Thời gian làm bài:** 100 phút
- **Tổng điểm:** 100 điểm
- **Môi trường:** IntelliJ IDEA, Java 17+, Spring Boot 3.x (H2 In-Memory Database)

---

## HƯỚNG DẪN LÀM BÀI

1. Mở project bằng **IntelliJ IDEA** (chọn `pom.xml` để load Maven dependencies).
2. Không sử dụng AI để sinh code. Bạn có thể chạy ứng dụng (`AuditExamApplication`) hoặc chạy Unit Test trực tiếp trên IDE để tự kiểm tra bài làm.
3. Làm bài trực tiếp vào các file được chỉ định dưới đây:

---

## CẤU TRÚC ĐỀ BÀI

### PHẦN 1: KIẾN THỨC NỀN TẢNG & CLEAN CODE (40 điểm)
- **Câu 1 – Câu 9 (36 điểm):** Mở file `PART1_THEORY_ANSWERS.md` và điền câu trả lời ngắn gọn, đúng trọng tâm.
- **Câu 10 – Clean Code (4 điểm):**
  - Mở `src/main/java/com/audit/exam/part1_cleancode/DiscountCalculator.java`.
  - Chỉ ra ít nhất **3 điểm vi phạm Clean Code** (ghi vào phần Câu 10 trong `PART1_THEORY_ANSWERS.md`) và **refactor trực tiếp** code trong class `DiscountCalculator.java` cho sạch, dễ bảo trì hơn.

---

### PHẦN 2: TÌNH HUỐNG & THỰC HÀNH (60 điểm)

#### Bài 1: Thiết kế API & Clean Code (20 điểm)
Package: `com.audit.exam.part2_task1_api`
1. Xem code hiện tại trong `UserController.java`, liệt kê ít nhất **4 vấn đề** về thiết kế API, kiến trúc hoặc xử lý lỗi vào file `ISSUES.md` *(8 điểm)*.
2. Refactor lại chức năng tạo User theo chuẩn **RESTful** và phân tầng `Controller -> Service -> Repository` *(12 điểm)*:
   - Tách **Request DTO** / **Response DTO** (không dùng Entity làm input/output API).
   - Có **Validation** (`@Valid`, `@NotBlank`, `@Email`...).
   - Dùng đúng **HTTP Status Code** (`201 Created`, `400 Bad Request`, `409 Conflict`...).
   - Có xử lý lỗi tập trung (`@RestControllerAdvice` / `@ExceptionHandler`).

#### Bài 2: SQL & JPA Transaction (20 điểm)
Package: `com.audit.exam.part2_task2_sql_tx`
1. **SQL (10 điểm):** Mở file `query.sql` và viết câu lệnh SQL lấy ra tên phòng ban (`department_name`) và **tổng lương** của từng phòng ban, chỉ hiển thị những phòng ban có tổng lương lớn hơn `50,000,000`, sắp xếp giảm dần theo tổng lương.
   *(Bạn có thể chạy `AuditExamApplication` và truy cập `http://localhost:8085/h2-console` với JDBC URL `jdbc:h2:mem:auditdb` để test câu SQL trên dữ liệu mẫu ở `data.sql`).*
2. **Transaction (10 điểm):** Mở `SalaryService.java`, đọc hàm `transferSalary(...)`:
   - Giải thích (ngay trong comment của file hoặc `PART1_THEORY_ANSWERS.md`): Nếu bước ghi log ném ra `IOException`, tiền của `fromEmpId` có bị trừ mất không? Vì sao?
   - Sửa code trong `SalaryService.java` để đảm bảo toàn vẹn dữ liệu.

#### Bài 3: Java 8 Stream & Unit Test (20 điểm)
1. **Java 8 Stream (10 điểm):**
   - Mở `src/main/java/com/audit/exam/part2_task3_stream/OrderCalculator.java`.
   - Hoàn thiện hàm `calculatePaidTotal(List<Order> orders)` bằng `Stream API` để tính tổng `amount` của các đơn hàng có `status` là `"PAID"` (xử lý an toàn nếu list rỗng, `null`, hoặc phần tử có `amount`/`status` bị `null`).
   - Chạy `OrderCalculatorTest.java` để kiểm chứng kết quả.
2. **Unit Test (10 điểm):**
   - Mở `src/test/java/com/audit/exam/part2_task1_api/UserServiceTest.java`.
   - Viết Unit Test (JUnit 5 + Mockito) cho `UserService.createUser(...)` ở Bài 1 trong trường hợp **email đã tồn tại** (kiểm tra hàm ném ra đúng Exception mong muốn và **không** gọi `userRepository.save(...)`).
