-- Bài 2.1:
-- Cho 2 bảng:
--   authors(id, name)
--   books(id, title, author_name, price, available, author_id)
--
-- Yêu cầu:
-- Viết câu lệnh SQL lấy ra tên sách (title), giá (price) và tên tác giả (author_name)
-- của những cuốn sách có giá từ 100,000 trở lên (price >= 100000),
-- sắp xếp theo giá tăng dần.

-- Viết câu SQL của bạn ở dưới đây:

select b.title, b.price, a.name as author_name from books b
inner join authors a on b.author_id = a.id
where b.price >= 100000
order by asc
