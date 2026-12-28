# BÀI TEST AUDIT INTERN LÊN FRESHER – BACKEND JAVA (ĐỀ 3)

- **Thời gian làm bài:** 100 phút
- **Tổng điểm:** 100 điểm
- **Môi trường:** IntelliJ IDEA, Java 17+, Spring Boot 3.x (H2 In-Memory Database)

---

## HƯỚNG DẪN LÀM BÀI

1. Mở project bằng **IntelliJ IDEA** (chọn `pom.xml` để load Maven dependencies).
2. Không sử dụng AI để sinh code. Hãy đảm bảo **code biên dịch được, chạy thử App hoặc Unit Test có sẵn** trước khi commit & push.
3. Tạo nhánh riêng từ `exam-v3` (ví dụ: `audit-Toan-v3`) để nộp bài. Không xóa file `.gitignore`.

---

## CẤU TRÚC ĐỀ BÀI

### PHẦN 1: KIẾN THỨC NỀN TẢNG & CLEAN CODE (40 điểm)
- **Câu 1 – Câu 9 (36 điểm):** Mở file `PART1_THEORY_ANSWERS.md` và điền câu trả lời ngắn gọn, đúng trọng tâm.
- **Câu 10 – Clean Code (4 điểm):**
  - Mở `src/main/java/com/audit/exam/part1_cleancode/OrderRanker.java`.
  - Chỉ ra ít nhất **3 điểm chưa tốt về Clean Code** (ghi vào phần Câu 10 trong `PART1_THEORY_ANSWERS.md`) và **viết lại** code trong class `OrderRanker.java` cho gọn, dễ đọc hơn.

---

### PHẦN 2: TÌNH HUỐNG & THỰC HÀNH (60 điểm)

#### Bài 1: API CRUD cơ bản (25 điểm)
Package: `com.audit.exam.part2_task1_api`
1. Xem code hiện tại trong `BookController.java`, liệt kê ít nhất **3 vấn đề** về thiết kế API, kiến trúc hoặc xử lý lỗi vào file `ISSUES.md` *(6 điểm)*.
2. Hoàn thiện chức năng tạo và lấy chi tiết Book theo chuẩn **RESTful** và phân tầng `Controller -> Service -> Repository` *(19 điểm)*:
   - Tạo `CreateBookRequest` (có `@Valid`, `@NotBlank`, `@Positive`...) và `BookResponse` (trả về `id`, `title`, `authorName`, `price`, `available`).
   - Tạo `BookService` (dùng Constructor Injection) với 2 hàm:
     - `createBook(CreateBookRequest request)`: tạo `new Book()`, lưu vào DB, trả về `BookResponse`.
     - `getBookById(Long id)`: tìm theo `id`, nếu không thấy thì ném `BookNotFoundException` (đã có sẵn class này).
   - Sửa `BookController` gọi `BookService`:
     - `POST /books` trả về HTTP Status `201 Created`.
     - `GET /books/{id}` trả về HTTP Status `200 OK`.
   - Bổ sung `@RestControllerAdvice` xử lý `BookNotFoundException` (trả `404 Not Found`) và lỗi validation (trả `400 Bad Request`).

#### Bài 2: SQL cơ bản & Đọc/Sửa Bug (20 điểm)
Package: `com.audit.exam.part2_task2_sql_tx`
1. **SQL cơ bản (10 điểm):** Mở file `query.sql` và viết câu lệnh SQL lấy ra tên sách (`title`), giá (`price`) và tên tác giả (`author_name`) của những cuốn sách có giá **từ `100,000` trở lên** (`price >= 100000`), sắp xếp theo **giá tăng dần**.
   *(Bạn có thể chạy `AuditExamApplication` và truy cập `http://localhost:8085/h2-console` với JDBC URL `jdbc:h2:mem:auditdb` để test câu SQL trên dữ liệu mẫu ở `data.sql`).*
2. **Đọc & Sửa Bug (10 điểm):** Mở `LibraryService.java`, đọc hàm `borrowBook(Long bookId)`:
   - Hàm đang có **2 lỗi logic / Transaction** khiến dữ liệu có thể bị sai. Hãy tìm, giải thích ngắn gọn ngay trong comment của file và sửa lại code cho đúng.

#### Bài 3: Java 8 Stream (15 điểm)
- Mở `src/main/java/com/audit/exam/part2_task3_stream/BookCalculator.java`.
- Hoàn thiện hàm `getAvailableBookTitles(List<BookItem> books)` bằng `Stream API` để lọc ra các cuốn sách đang `available == true`, trả về danh sách tên sách (`List<String>`).
- Yêu cầu: Xử lý an toàn nếu danh sách `null`/rỗng hoặc có phần tử/`title` bị `null`.
- Bấm **Run** file `src/test/java/com/audit/exam/part2_task3_stream/BookCalculatorTest.java` để kiểm tra kết quả (không cần tự viết thêm Unit Test).
