# 📱 ỨNG DỤNG CAMPUS QUEST

### 🎓 1. Lớp học phần
Lớp học phần: 126LTDD02

### 👨‍🏫 2. Giảng viên hướng dẫn
Giảng viên: ThS. Đỗ Phú Huy

### 👥 3. Nhóm thực hiện
Nhóm: 21

### 📌 4. Đề tài
Xây dựng ứng dụng Gamification khuyến khích sinh viên tham gia hoạt động (Campus Quest)

### 👨‍💻 5. Thành viên
- Nguyễn Doãn Vinh Huy
- Phạm Thị Nhật Kiều

### 📝 6. Mô tả đề tài
Campus Quest là ứng dụng di động dành cho sinh viên nhằm tạo động lực và thúc đẩy tinh thần chủ động tham gia các hoạt động học tập, phong trào, câu lạc bộ và hội thảo chuyên đề trong nhà trường.

Khác với các ứng dụng quản lý thông thường chỉ dừng lại ở việc cung cấp thông tin, Campus Quest áp dụng cơ chế game hóa để biến mỗi hoạt động thành các nhiệm vụ có mục tiêu rõ ràng, kèm theo hệ thống tích lũy điểm số và danh hiệu. Ứng dụng tích hợp hệ sinh thái phần thưởng kép gồm:
1. **Điểm kinh nghiệm (XP):** Dùng để thăng cấp độ, vinh danh trên bảng xếp hạng và đổi các phần quà giá trị tại cửa hàng phần thưởng.
2. **Điểm rèn luyện (ĐRL):** Phục vụ đánh giá hạnh kiểm và xếp loại rèn luyện định kỳ của nhà trường.

Đặc biệt, hệ thống xây dựng mô hình tương tác hai chiều chặt chẽ giữa sinh viên và Ban Chủ Nhiệm Khoa hoặc giảng viên cố vấn: hỗ trợ điểm danh thông minh tại hội trường, nộp và xét duyệt minh chứng trực tuyến, giúp số hóa toàn diện quy trình quản lý phong trào, minh bạch hóa điểm số và tạo động lực thi đua sôi nổi trong sinh viên.

### ✨ 7. Chức năng chính

#### A. Phân hệ Sinh viên
- 📋 **Quản lý & Tham gia nhiệm vụ:** Duyệt danh sách hoạt động theo các chủ đề học thuật, tình nguyện, thể thao và hội thảo; tra cứu chi tiết thể lệ, địa điểm, thời gian, hạn mức số lượng và phần thưởng; điểm danh hàng ngày và check-in tại hội trường bằng mã QR.
- 🏆 **Cơ chế game hóa & Bảng xếp hạng:** Hệ thống thăng cấp bậc gắn liền với các danh hiệu thi đua; bảng xếp hạng tuần và học kỳ cập nhật theo thời gian thực cùng bục vinh danh Top 3 sinh viên tiêu biểu.
- 📸 **Nộp minh chứng hoạt động:** Nộp ảnh check-in thực tế kèm xác thực vị trí GPS tại hội trường; làm bài kiểm tra trắc nghiệm củng cố kiến thức sau sự kiện; nộp minh chứng hỗ trợ ban tổ chức với hệ số thưởng đặc biệt.
- 🎁 **Cửa hàng đổi quà:** Xem danh mục phần thưởng đa dạng gồm quà tặng hiện vật và voucher điện tử; sử dụng điểm tích lũy để đổi quà trực tiếp trên ứng dụng.
- 👤 **Hồ sơ cá nhân & Huy hiệu:** Quản lý thông tin tài khoản, theo dõi số lượng nhiệm vụ đã hoàn thành, cấp độ, điểm rèn luyện và bộ sưu tập huy hiệu thành tích đạt được.

#### B. Phân hệ Ban Chủ Nhiệm Khoa & Giảng viên cố vấn
- 📊 **Bảng điều khiển tổng quan:** Theo dõi số lượng sinh viên tham gia, số nhiệm vụ đang mở và tiến độ thi đua của các khóa lớp; giám sát số lượng hồ sơ minh chứng cần xử lý.
- ✅ **Xét duyệt minh chứng trực tuyến:** Giao diện phân loại danh sách hồ sơ chờ duyệt và đã duyệt; kiểm tra đối chiếu dữ liệu tọa độ GPS, kết quả kiểm tra và ảnh thực tế; phê duyệt hoặc từ chối nhanh chóng, tự động cộng điểm cho sinh viên ngay khi duyệt.
- ➕ **Quản lý & Khởi tạo nhiệm vụ:** Đăng tải hoạt động mới, thiết lập nội dung, địa điểm, thời gian tổ chức, chỉ tiêu số lượng và định mức điểm thưởng.
- 👥 **Quản lý & Thi đua sinh viên:** Bục vinh danh sinh viên xuất sắc; tra cứu danh sách hồ sơ sinh viên toàn khoa; hỗ trợ cộng trừ điểm rèn luyện trực tiếp, xuất danh sách theo dõi và gửi thông báo khích lệ.

### 🛠️ 8. Công nghệ dự kiến sử dụng
- 🟣 Ngôn ngữ: Kotlin
- 🤖 IDE: Android Studio
- 🎨 Thiết kế giao diện: Figma
- 📱 Nền tảng: Android


## Cấu trúc phân hệ
1. **Phân hệ Sinh viên:** Đăng nhập/Đăng ký, Nhiệm vụ & Điểm danh XP, Chi tiết nhiệm vụ, Sự kiện, Nộp minh chứng, Đổi quà & Voucher QR, Lịch sử hoạt động/đổi quà, Trang cá nhân & Bảng xếp hạng.
2. **Phân hệ Chủ nhiệm Khoa:** Đăng nhập/Đăng ký Khoa, Tổng quan Khoa, Quản lý & Thiết lập nhiệm vụ mới (nhập XP & ĐRL động), Duyệt minh chứng sinh viên, Bảng xếp hạng Khoa & Xuất thống kê Top 3 Excel.

## Hướng dẫn cài đặt & chạy dự án
1. Clone repository:
   ```bash
   git clone https://github.com/vhuy22082005/Link_git_nhom21.git
   ```
2. Mở thư mục dự án bằng **Android Studio**.
3. Chờ Gradle Sync hoàn tất.
4. Chọn máy ảo Android (Android Emulator API 30+) hoặc thiết bị thật và bấm **Run (`Shift + F10`)**.

## Tài liệu đính kèm (`docs/`)
- `docs/Bang_phan_cong_nhiem_vu_Nhom_21.docx` — Bảng phân công nhiệm vụ & kế hoạch thực hiện
- `docs/Thiet_ke_phac_thao_Figma.md` — Phác thảo giao diện & link Figma
- `docs/TestCase_Campus_Quest.md` — Kịch bản kiểm thử toàn bộ 2 phân hệ
- `docs/Bao cao Campus Quest.docx` — Báo cáo đồ án hoàn chỉnh
