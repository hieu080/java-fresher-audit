-- Bài 2.1:
-- Cho 2 bảng:
--   categories(id, name)
--   products(id, sku, name, price, cost_price, stock, active, category_id)
--
-- Yêu cầu:
-- Viết câu lệnh SQL lấy ra tên danh mục (category_name) và số lượng sản phẩm (product_count)
-- của từng danh mục, chỉ hiển thị những danh mục có từ 2 sản phẩm trở lên,
-- sắp xếp giảm dần theo product_count.

-- Viết câu SQL của bạn ở dưới đây:

select c.name as category_name, count(p.id) as product_count from categories c
join products p on c.id = p.category_id
group by c.name, p.id
having count(p.id) > 2
order by product_count asc