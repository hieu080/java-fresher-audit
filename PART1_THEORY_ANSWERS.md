# PHẦN 1: TRẢ LỜI KIẾN THỨC NỀN TẢNG (40 điểm)

*(Mỗi câu 4 điểm – Hãy trả lời ngắn gọn, đúng trọng tâm ngay dưới mỗi câu hỏi)*

---

## 1. Java Core (12 điểm)

### Câu 1:
Phân biệt `ArrayList` và `LinkedList`. Trong dự án REST API thông thường (lấy danh sách từ DB rồi trả về JSON), nên dùng loại nào? Vì sao?

**Trả lời:**
> 

---

### Câu 2:
Điều gì xảy ra nếu bạn override `equals()` nhưng **không** override `hashCode()` khi đưa object đó làm key trong `HashMap` hoặc phần tử trong `HashSet`?

**Trả lời:**
> 

---

### Câu 3:
Cho đoạn code sau, kết quả in ra là gì và tại sao?
```java
String s1 = "hello";
String s2 = new String("hello");
System.out.println(s1 == s2);
System.out.println(s1.equals(s2));
```

**Trả lời:**
> 

---

## 2. Spring Boot & RESTful API (8 điểm)

### Câu 4:
Tại sao trong Spring Boot người ta khuyến khích dùng **Constructor Injection** thay vì Field Injection (`@Autowired` trực tiếp lên field)?

**Trả lời:**
> 

---

### Câu 5:
Tại sao không nên dùng trực tiếp **Entity** làm request body / response body cho API mà phải tách ra **DTO**?

**Trả lời:**
> 

---

## 3. Database & JPA/Hibernate (8 điểm)

### Câu 6:
Phân biệt `FetchType.LAZY` và `FetchType.EAGER`. Lỗi **N+1 query** là gì và nêu 1 cách khắc phục trong Spring Data JPA.

**Trả lời:**
> 

---

### Câu 7:
Mặc định `@Transactional` của Spring sẽ rollback khi gặp loại Exception nào (`Checked` hay `Unchecked`)? Nếu muốn rollback cho cả `Checked Exception` thì cấu hình thế nào?

**Trả lời:**
> 

---

## 4. Công cụ & Quy trình dự án (8 điểm)

### Câu 8:
Khi đang code ở nhánh `feature/login` và muốn lấy code mới nhất từ nhánh `develop` về để xử lý conflict trước khi tạo Pull Request, bạn sẽ dùng những lệnh Git nào?

**Trả lời:**
> 

---

### Câu 9:
Khi ứng dụng trên server báo lỗi `NullPointerException` ở log, bạn cần đọc thông tin gì trong **Stacktrace** để xác định nhanh vị trí lỗi?

**Trả lời:**
> 

---

## 5. Clean Code (4 điểm)

### Câu 10:
Xem hàm `calc(int t, double p)` trong `src/main/java/com/audit/exam/part1_cleancode/DiscountCalculator.java`.
1. Chỉ ra ít nhất **3 điểm vi phạm Clean Code** ở dưới đây.
2. Refactor trực tiếp code trong file `DiscountCalculator.java`.

**Trả lời (3+ điểm vi phạm):**
> 
