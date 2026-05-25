Giải thích sự khác biệt cơ bản giữa HTTP POST và HTTP PUT về mục đích và tính chất 'idempotent'.

- HTTP POST dùng để thêm dữ liệu. Ghi đè
- HTTP PUT dùng để cập nhật dữ liệu. Cộng dồn, thêm mới

Tại sao việc sử dụng POST cho cả tạo mới và cập nhật trong trường hợp được cung cấp ở trên lại dễ dẫn đến lỗi dữ liệu trùng lặp?
- Tại POST là thêm mới vào chứ ko phải đè lại dữ liệu hiện có 
