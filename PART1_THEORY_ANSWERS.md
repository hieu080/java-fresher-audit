# PHẦN 1: TRẢ LỜI KIẾN THỨC NỀN TẢNG (40 điểm)

*(Mỗi câu 4 điểm – Hãy trả lời ngắn gọn, đúng trọng tâm ngay dưới mỗi câu hỏi)*

---

## 1. Java Core (12 điểm)

### Câu 1:
Phân biệt `String` và `StringBuilder`. Khi cần nối chuỗi trong một vòng lặp lớn (ví dụ lặp 10.000 lần), nên dùng loại nào? Vì sao?

**Trả lời:**
> 

---

### Câu 2:
Phân biệt `Checked Exception` và `Unchecked Exception`. Cho ví dụ mỗi loại và nêu lý do tại sao không nên viết `catch (Exception e) {}` trống (nuốt exception)?

**Trả lời:**
> 

---

### Câu 3:
`Optional` trong Java 8 dùng để làm gì? Phân biệt `orElse(...)` và `orElseThrow(...)` khi lấy dữ liệu từ `Repository`.

**Trả lời:**
> 

---

## 2. Spring Boot & RESTful API (8 điểm)

### Câu 4:
Phân biệt `@Component`, `@Service`, và `@Repository` trong Spring Boot.

**Trả lời:**
> 

---

### Câu 5:
Khi thiết kế REST API, phân biệt `PUT` và `PATCH`. Nêu ý nghĩa ngắn gọn của các HTTP Status Code sau: `201`, `400`, `404`, `409`, `500`.

**Trả lời:**
> 

---

## 3. Database & JPA/Hibernate (8 điểm)

### Câu 6:
Trong SQL, phân biệt `WHERE` và `HAVING`. Khi nào bắt buộc phải dùng `HAVING`?

**Trả lời:**
> 

---

### Câu 7:
`Index` trong Database là gì? Tại sao đánh Index giúp `SELECT` nhanh hơn nhưng nếu lạm dụng nhiều Index trên một bảng lại gây chậm cho `INSERT`/`UPDATE`?

**Trả lời:**
> 

---

## 4. Công cụ & Quy trình dự án (8 điểm)

### Câu 8:
Khi `git merge` hoặc `git pull` gặp **merge conflict**, Git sẽ đánh dấu file bị xung đột bằng các ký tự `<<<<<<<`, `=======`, `>>>>>>>`. Hãy giải thích ý nghĩa của từng đoạn đó và nêu các bước lệnh Git để hoàn tất sau khi sửa xong conflict.

**Trả lời:**
> 

---

### Câu 9:
Tại sao trong dự án thực tế không được dùng `System.out.println()` để ghi log mà phải dùng Logger (như `@Slf4j` / `Logback`)?

**Trả lời:**
> 

---

## 5. Clean Code (4 điểm)

### Câu 10:
Xem hàm `check(...)` trong `src/main/java/com/audit/exam/part1_cleancode/OrderValidator.java`.
1. Chỉ ra ít nhất **3 điểm vi phạm Clean Code** ở dưới đây.
2. Refactor trực tiếp code trong file `OrderValidator.java`.

**Trả lời (3+ điểm vi phạm):**
> 
