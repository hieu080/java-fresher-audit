# PHẦN 1: TRẢ LỜI KIẾN THỨC NỀN TẢNG (40 điểm)

*(Mỗi câu 4 điểm – Hãy trả lời ngắn gọn, đúng trọng tâm ngay dưới mỗi câu hỏi)*

---

## 1. Java Core (12 điểm)

### Câu 1:
Phân biệt `List` và `Set` trong Java Collections. Khi nào nên dùng `Set`?

**Trả lời:**
> 
List là danh sách cho phép các phần tử trùng lặp, có thứ tự . Set các phần tử không được trùng lặp
Dùng set khi muốn đảm bảo dữ liệu là duy nhất và kiểm tra tồn tại(contains) nhanh
---

### Câu 2:
`NullPointerException` (NPE) là gì? Nêu ít nhất **2 cách** thường dùng để phòng tránh lỗi NPE khi viết code Java.

**Trả lời:**
> 
là 1 unchecked exception, xảy ra khi cố sử dụng 1 biến tham chiếu tới 1 giá trị null như thể nó đang trỏ tới 1 đối tượng hợp lệ
cách phòng tránh:
- kiểm tra null trước khi dùng
- đặt hằng số trước khi mà dùng equals()
- sử dụng optional<>
- Trả về tập rỗng List.of() thay vì null
---

### Câu 3:
Trong cấu trúc `try - catch - finally`, khối `finally` dùng để làm gì? Nếu bên trong khối `try` có lệnh `return` thì khối `finally` có chạy không?

**Trả lời:**
> 
khối finally luôn chạy dù có lỗi hay không nên dùng để thực hiện lệnh bên trong(ví dụ như thông báo) dù chương trình có lỗi hay không
khối `try` có lệnh `return` thì finally vẫn chạy
---

## 2. Spring Boot & RESTful API (8 điểm)

### Câu 4:
Mô tả ngắn gọn luồng đi cơ bản của 1 request trong Spring Boot (`Controller -> Service -> Repository`) và nhiệm vụ chính của từng tầng.

**Trả lời:**
> 
Tại controler request truyền sang service xử lý nghiệp vụ chính, dùng Repository làm việc với DB rồi trả ngược lại dữ liệu Service -> Controller. tại Controller tạo response trả về cho client
tầng controller:tầng nhận và validate dữ liệu đầu vào , trả dữ liệu cho phía giao diện
tầng Service: tầng xử lý logic nghiệp vụ
Tầng Repository: truy vấn dữ liệu và trả về lỗi exception cho database
---

### Câu 5:
Nêu ý nghĩa của 4 HTTP Method (`GET`, `POST`, `PUT`, `DELETE`) và 4 HTTP Status Code cơ bản (`200`, `201`, `400`, `404`).

**Trả lời:**
> 
GET: lấy dữ liệu , POST: truyền dữ liệu lên, PUT: chỉnh sửa toàn bộ dữ liệu, DELETE: xóa dữ liệu nhưng còn cấu trúc bảng
200: ok (thành công), 201: created (tạo mới dữ liệu), 400: bad request (sai dữ liệu truyền lên), 404: not found(không tim thấy dữ liệu)
---

## 3. Database & JPA (8 điểm)

### Câu 6:
Phân biệt `INNER JOIN` và `LEFT JOIN` trong SQL.

**Trả lời:**
> 
inner join: lấy phần giao giữa 2 bảng
left join: lấy toàn bộ phần tử bên bảng trái, nếu phần bên phải không giao thì null
---

### Câu 7:
Trong JPA, các annotation `@Entity`, `@Table`, `@Id`, `@GeneratedValue` dùng để làm gì?

**Trả lời:**
> 
Entity để đánh dấu class này là 1 đối tượng
Table: ánh xạ với bảng trong database
Id: Đánh dấu trường này là khóa chính
GeneratedValue: sinh id tự động (tăng, uuid,..)
---

## 4. Git & Debug (8 điểm)

### Câu 8:
Giải thích ngắn gọn tác dụng của các lệnh Git cơ bản sau: `git status`, `git pull`, `git checkout -b <tên-nhánh>`, `git add`, `git commit`, `git push`.

**Trả lời:**
> 
git status: xem trạng thái các file hiện tại, 
git pull: fetch và merger code mới trên remote
git checkout -b <ten-nhanh> : tạo và chuyển sang nhánh mới
git add: lưu sự thay đổi vào local, 
git commit: đính kèm nội dung những phần đã git add, 
git push: đẩy lên remote
---

### Câu 9:
Khi gọi một API và bị báo lỗi `500 Internal Server Error`, bạn sẽ kiểm tra những thông tin gì trên Console / IDE để tìm ra nguyên nhân?

**Trả lời:**
> 
khi báo lỗi đọc stack trace
- dòng đầu tiên hiện tên lỗi
- dòng at đầu tiên thuộc package chỉ hàm bị lỗi
- dòng caused by đầu tiên là nguyên nhân gây lỗi
Sau đó tái hiện lỗi rồi debug, sửa lỗi
---

## 5. Clean Code (4 điểm)

### Câu 10:
Xem hàm `rank(...)` trong `src/main/java/com/audit/exam/part1_cleancode/OrderRanker.java`.
1. Chỉ ra ít nhất **3 điểm chưa tốt về Clean Code** ở dưới đây.
2. Viết lại code trong file `OrderRanker.java` cho gọn, dễ đọc hơn.

**Trả lời (3+ điểm chưa tốt):**
>
Tên biến, hàm không rõ nghĩa
các từ khóa GOLD,... nên dùng enum
if-else lồng nhau, không return sớm 
