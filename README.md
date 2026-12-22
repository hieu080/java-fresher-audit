# BÀI TEST AUDIT INTERN LÊN FRESHER – BACKEND JAVA (ĐỀ 2)

- **Thời gian làm bài:** 100 phút
- **Tổng điểm:** 100 điểm
- **Môi trường:** IntelliJ IDEA, Java 17+, Spring Boot 3.x (H2 In-Memory Database)

---

## HƯỚNG DẪN LÀM BÀI

1. Mở project bằng **IntelliJ IDEA** (chọn `pom.xml` để load Maven dependencies).
2. Không sử dụng AI để sinh code. Hãy đảm bảo **code biên dịch được và chạy thử Unit Test** trước khi commit & push.
3. Tạo nhánh riêng từ `exam-v2` (ví dụ: `audit-Toan-v2`) để nộp bài. Không xóa file `.gitignore`.

---

## CẤU TRÚC ĐỀ BÀI

### PHẦN 1: KIẾN THỨC NỀN TẢNG & CLEAN CODE (40 điểm)
- **Câu 1 – Câu 9 (36 điểm):** Mở file `PART1_THEORY_ANSWERS.md` và điền câu trả lời ngắn gọn, đúng trọng tâm.
- **Câu 10 – Clean Code (4 điểm):**
  - Mở `src/main/java/com/audit/exam/part1_cleancode/OrderValidator.java`.
  - Chỉ ra ít nhất **3 điểm vi phạm Clean Code** (ghi vào phần Câu 10 trong `PART1_THEORY_ANSWERS.md`) và **refactor trực tiếp** code trong class `OrderValidator.java`.

---

### PHẦN 2: TÌNH HUỐNG & THỰC HÀNH (60 điểm)

#### Bài 1: Thiết kế API & Clean Code (20 điểm)
Package: `com.audit.exam.part2_task1_api`
1. Xem code hiện tại trong `ProductController.java`, liệt kê ít nhất **4 vấn đề** về thiết kế API, kiến trúc hoặc xử lý lỗi vào file `ISSUES.md` *(8 điểm)*.
2. Refactor lại chức năng tạo sản phẩm theo chuẩn **RESTful** và phân tầng `Controller -> Service -> Repository` *(12 điểm)*:
   - Tách **Request DTO** / **Response DTO** (không dùng Entity làm input/output API, không lộ thông tin nội bộ như `costPrice`).
   - Có **Validation** (`@Valid`, `@NotBlank`, `@Positive`...).
   - Dùng đúng **HTTP Status Code** (`201 Created`, `400 Bad Request`, `409 Conflict`...).
   - Có xử lý lỗi tập trung (`@RestControllerAdvice` / `@ExceptionHandler`).

#### Bài 2: SQL & JPA Transaction (20 điểm)
Package: `com.audit.exam.part2_task2_sql_tx`
1. **SQL (10 điểm):** Mở file `query.sql` và viết câu lệnh SQL lấy ra tên danh mục (`category_name`) và **số lượng sản phẩm** (`product_count`) của từng danh mục, chỉ hiển thị những danh mục có **từ 2 sản phẩm trở lên**, sắp xếp giảm dần theo `product_count`.
   *(Bạn có thể chạy `AuditExamApplication` và truy cập `http://localhost:8085/h2-console` với JDBC URL `jdbc:h2:mem:auditdb` để test câu SQL trên dữ liệu mẫu ở `data.sql`).*
2. **Transaction (10 điểm):** Mở `StockService.java`, đọc hàm `updateStockAndNotify(...)`:
   - Giải thích (ngay trong comment của file): Khi `sendNotification()` ném ra `RuntimeException` và bị `try-catch` bắt lại, thay đổi `stock` trong DB có được rollback không? Vì sao?
   - Sửa code trong `StockService.java` để đảm bảo toàn vẹn dữ liệu.

#### Bài 3: Java 8 Stream & Unit Test (20 điểm)
1. **Java 8 Stream (10 điểm):**
   - Mở `src/main/java/com/audit/exam/part2_task3_stream/ProductCalculator.java`.
   - Hoàn thiện hàm `getActiveProductNamesUpperCase(List<ProductItem> products)` bằng `Stream API` để lọc ra các sản phẩm đang `active == true` và `price > 0`, trả về danh sách tên sản phẩm viết **in hoa** (`List<String>`). Xử lý an toàn nếu list `null`/rỗng hoặc phần tử có `name`/`price` bị `null`.
   - Chạy `ProductCalculatorTest.java` để kiểm chứng kết quả.
2. **Unit Test (10 điểm):**
   - Mở `src/test/java/com/audit/exam/part2_task2_sql_tx/StockServiceTest.java`.
   - Khung test đã khai báo sẵn `@Mock`, `@InjectMocks` và dữ liệu mẫu. Bạn chỉ cần hoàn thiện nội dung 1 test case `getProductOrThrow_whenNotFound_shouldThrowException()` (stub `findById` trả về rỗng và kiểm tra ném đúng Exception).
