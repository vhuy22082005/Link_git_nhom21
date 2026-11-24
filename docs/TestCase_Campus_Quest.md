# Kịch Bản Kiểm Thử (Test Cases) — Campus Quest

- **Người thực hiện kiểm thử:** Phạm Thị Nhật Kiều (`23115141122110`)
- **Môi trường kiểm thử:** Android Emulator (Pixel 2 API 31) — Cơ sở dữ liệu offline SQLite (`LocalDatabaseHelper.kt`)

| Mã TC | Phân hệ | Chức năng | Các bước thực hiện | Kết quả mong đợi | Trạng thái |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC01 | Sinh viên | Đăng nhập Sinh viên | Nhập tài khoản hợp lệ -> Bấm Đăng nhập | Chuyển vào `ManHinhNhiemVuActivity`, lưu phiên qua `SessionManager` | Pass |
| TC02 | Sinh viên | Điểm danh hằng ngày | Bấm nút `+10 Điểm danh` tại trang Nhiệm vụ | Cộng +10 XP vào tài khoản và cập nhật thanh tiến trình | Pass |
| TC03 | Sinh viên | Lọc danh mục Quest | Chọn chip `Học thuật` / `Tình nguyện` / `Tất cả` | Danh sách nhiệm vụ lọc đúng theo loại hoạt động | Pass |
| TC04 | Sinh viên | Nộp minh chứng | Mở chi tiết nhiệm vụ -> Chọn ảnh -> Nhập ghi chú -> Gửi | Chuyển sang màn hình Nộp minh chứng thành công | Pass |
| TC05 | Sinh viên | Đổi quà & Voucher | Chọn quà đủ XP -> Xác nhận kích cỡ/SĐT -> Đổi ngay | Trừ XP tương ứng, hiển thị Voucher & lưu lịch sử đổi quà | Pass |
| TC06 | Sinh viên | Cá nhân & Xếp hạng | Mở tab `Thành tích` | Hiển thị đúng XP, cấp độ, lịch sử và Top 3 sinh viên | Pass |
| TC07 | Chủ nhiệm Khoa | Đăng nhập Khoa | Nhập tài khoản cán bộ Khoa -> Đăng nhập | Chuyển vào `ManHinhTongQuanKhoaActivity` | Pass |
| TC08 | Chủ nhiệm Khoa | Tạo nhiệm vụ mới | Mở `Quests` -> Tạo mới -> Nhập tên, XP, ĐRL -> Phát hành | Nhiệm vụ mới lưu vào SQLite và hiển thị ở Tổng quan Khoa | Pass |
| TC09 | Chủ nhiệm Khoa | Duyệt minh chứng | Mở `Duyệt điểm` -> Bấm duyệt từng hồ sơ / `Duyệt cả 3 hồ sơ` | Số `Chờ duyệt` giảm về 0, `Đã duyệt` tăng tương ứng | Pass |
| TC10 | Chủ nhiệm Khoa | Xuất bảng xếp hạng | Mở `Xếp hạng` -> Bấm `Xuất ĐRL (.Excel)` | Hiển thị bảng thống kê Top 3 (`Top3_XepHang_Khoa.xlsx`) | Pass |
