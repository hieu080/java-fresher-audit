# PHẦN 1: TRẢ LỜI KIẾN THỨC NỀN TẢNG (40 điểm)

*(Mỗi câu 4 điểm – Hãy trả lời ngắn gọn, đúng trọng tâm ngay dưới mỗi câu hỏi)*

---

## 1. Java Core (12 điểm)

### Câu 1:
Phân biệt `String` và `StringBuilder`. Khi cần nối chuỗi trong một vòng lặp lớn (ví dụ lặp 10.000 lần), nên dùng loại nào? Vì sao?

**Trả lời:**
String là bất biến khi đã nối chuỗi sẽ tạo ra chuỗi mới còn StringBuilder thì không nên khi nối chuỗi trong một vòng lặp lớn nên dùng StringBuilder
---

### Câu 2:
Phân biệt `Checked Exception` và `Unchecked Exception`. Cho ví dụ mỗi loại và nêu lý do tại sao không nên viết `catch (Exception e) {}` trống (nuốt exception)?

**Trả lời:**
> 
Checked Exception là bắt buộc phải xử lý try-catch hoặc throws, còn Unchecked Exception thì không bắt buộc
Checked Exception: IOException
Unchecked Exception: NullPointException
Không nên nuốt exception vì  ,trong Trasaction không trả lỗi sẽ không rollback
---

### Câu 3:
`Optional` trong Java 8 dùng để làm gì? Phân biệt `orElse(...)` và `orElseThrow(...)` khi lấy dữ liệu từ `Repository`.

**Trả lời:**
> 
Optional là tạo ra một hộp rỗng
orElse() vẫn thực hiện hàm bên trong còn orElsethrow chỉ thực hiện khi đối tượng rỗng
---

## 2. Spring Boot & RESTful API (8 điểm)

### Câu 4:
Phân biệt `@Component`, `@Service`, và `@Repository` trong Spring Boot.

**Trả lời:**
> 
Component là Bean chung chung, Service là bean tầng xử lý nghiệp vụ, Repository là bean tầng dữ liệu, chuyển lỗi Database sang exception cho spring
---

### Câu 5:
Khi thiết kế REST API, phân biệt `PUT` và `PATCH`. Nêu ý nghĩa ngắn gọn của các HTTP Status Code sau: `201`, `400`, `404`, `409`, `500`.

**Trả lời:**
> 
PUT: thay thế toàn bộ dữ liệu đích, PATCH chỉ thay thế một phần
201: created (tạo mới thành công), 400: bad request( dữ liệu lên sai), 404: not found(không tìm thấy dữ liệu), 409: conflict(xung đột) ,500:internal server error (lỗi phía server)
---

## 3. Database & JPA/Hibernate (8 điểm)

### Câu 6:
Trong SQL, phân biệt `WHERE` và `HAVING`. Khi nào bắt buộc phải dùng `HAVING`?

**Trả lời:**
> 
Where là lọc dữ liệu trước khi gom nhóm, Having là lọc dữ liệu sau khi đã dùng having(gom nhóm)
bắt buộc dùng Having khi cần xử lý nhóm dữ liệu như tính tổng, đếm, tính trung bình,...
---

### Câu 7:
`Index` trong Database là gì? Tại sao đánh Index giúp `SELECT` nhanh hơn nhưng nếu lạm dụng nhiều Index trên một bảng lại gây chậm cho `INSERT`/`UPDATE`?

**Trả lời:**
> 
Index trong DB giống như danh mục, đánh index giúp select nhanh hơn vì index trỏ nhanh về dữ liệu, nhưng khi thêm sẽ gây chậm
---

## 4. Công cụ & Quy trình dự án (8 điểm)

### Câu 8:
Khi `git merge` hoặc `git pull` gặp **merge conflict**, Git sẽ đánh dấu file bị xung đột bằng các ký tự `<<<<<<<`, `=======`, `>>>>>>>`. Hãy giải thích ý nghĩa của từng đoạn đó và nêu các bước lệnh Git để hoàn tất sau khi sửa xong conflict.

**Trả lời:**
> 
`<<<<<<<`HEAD
Phần code của bạn
`=======`
Phần code của người kia
`>>>>>>>`
Các lệnh git sau khi sửa conflict xong  
git add .
git commit -m ""
git push
Tạo Pull Request
---

### Câu 9:
Tại sao trong dự án thực tế không được dùng `System.out.println()` để ghi log mà phải dùng Logger (như `@Slf4j` / `Logback`)?

**Trả lời:**
> 
Vì Logger có mức, thời gian, và ghi được ra file
---

## 5. Clean Code (4 điểm)

### Câu 10:
Xem hàm `check(...)` trong `src/main/java/com/audit/exam/part1_cleancode/OrderValidator.java`.
1. Chỉ ra ít nhất **3 điểm vi phạm Clean Code** ở dưới đây.
2. Refactor trực tiếp code trong file `OrderValidator.java`.

**Trả lời (3+ điểm vi phạm):**
> 
tên hàm check, các biến chưa có ý nghĩa
nuốt exception
if-else lồng nhau nhiều
dùng equals() phải để giá trị cố định equals 