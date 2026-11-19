package com.example.apphotngsinhvin

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhTongQuanKhoaBinding

class ManHinhTongQuanKhoaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhTongQuanKhoaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhTongQuanKhoaBinding.inflate(layoutInflater)
        setContentView(b.root)

        caiDatBottomNav()
        khoiTaoDanhSachQuest()

        b.btnNapQuy.setOnClickListener { Toast.makeText(this, "Mở màn hình Nạp quỹ điểm...", Toast.LENGTH_SHORT).show() }
        b.btnXuatBaoCao.setOnClickListener { Toast.makeText(this, "Đang xuất báo cáo...", Toast.LENGTH_SHORT).show() }
        b.btnXemTatCa.setOnClickListener { Toast.makeText(this, "Xem tất cả nhiệm vụ", Toast.LENGTH_SHORT).show() }
        val moTaoNhiemVu = {
            startActivity(Intent(this, ManHinhTaoNhiemVuActivity::class.java))
        }
        b.btnTaoNhiemVu.setOnClickListener { moTaoNhiemVu() }

        val moDuyetMinhChung = {
            startActivity(Intent(this, ManHinhDuyetMinhChungActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            })
        }
        b.btnDuyetBanner.setOnClickListener { moDuyetMinhChung() }
        b.cardChoDuyet.setOnClickListener { moDuyetMinhChung() }
    }

    private fun caiDatBottomNav() {
        val mauActive = ContextCompat.getColor(this, R.color.primary)
        b.bottomNav.ivTongQuan.imageTintList = ColorStateList.valueOf(mauActive)
        b.bottomNav.tvTongQuan.setTextColor(mauActive)
        b.bottomNav.tvTongQuan.typeface = android.graphics.Typeface.DEFAULT_BOLD

        b.bottomNav.tabDuyetDiem.setOnClickListener {
            startActivity(Intent(this, ManHinhDuyetMinhChungActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            })
        }
        b.bottomNav.tabQuests.setOnClickListener {
            startActivity(Intent(this, ManHinhTaoNhiemVuActivity::class.java))
        }
        b.bottomNav.tabSinhVien.setOnClickListener {
            startActivity(Intent(this, ManHinhSinhVienKhoaActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            })
        }
        b.bottomNav.tabBaoCao.setOnClickListener { Toast.makeText(this, "Mục Báo cáo đang cập nhật", Toast.LENGTH_SHORT).show() }
    }

    private fun khoiTaoDanhSachQuest() {
        val ds = listOf(
            QuestKhoa(
                maQuest = "#QUEST-204",
                tieuDe = "Workshop Android Cơ Bản & Di Động",
                donVi = "CLB GDSC • Khoa CNTT",
                trangThai = "ĐANG MỞ ĐĂNG KÝ",
                bgTrangThaiRes = R.drawable.bg_pill_dark_green,
                mauTextTrangThai = Color.WHITE,
                iconRes = R.drawable.ic_screen_code,
                bgIconRes = R.drawable.bg_pill_blue,
                xp = 50,
                drl = 5,
                tagPhuText = "Người Học Hỏi",
                tagPhuIconRes = R.drawable.ic_medal_award,
                bgTagPhuRes = R.drawable.bg_pill_purple,
                tienDoText = "84/100 Sinh viên đã tham gia",
                tienDoPhanTram = "84%",
                progress = 84
            ),
            QuestKhoa(
                maQuest = "#QUEST-188",
                tieuDe = "Cuộc thi Hackathon Khoa CNTT 2025",
                donVi = "Đoàn Khoa CNTT chủ trì",
                trangThai = "ĐANG NỘP BÀI",
                bgTrangThaiRes = R.drawable.bg_pill_light_blue,
                mauTextTrangThai = ContextCompat.getColor(this, R.color.primary),
                iconRes = R.drawable.ic_trophy,
                bgIconRes = R.drawable.bg_pill_amber,
                xp = 150,
                drl = 10,
                tagPhuText = "Giấy khen Khoa",
                tagPhuIconRes = R.drawable.ic_badge_ribbon,
                bgTagPhuRes = R.drawable.bg_pill_amber,
                tienDoText = "32 đội đã nộp đồ án vòng loại",
                tienDoPhanTram = "Vòng 1",
                progress = 60
            ),
            QuestKhoa(
                maQuest = "#QUEST-192",
                tieuDe = "Ngày hội Mentor: K24 Tân Sinh Viên",
                donVi = "Hội trường C • 60 Cặp Mentor",
                trangThai = "ĐÃ CHỐT DANH SÁCH",
                bgTrangThaiRes = R.drawable.bg_pill_gray_light,
                mauTextTrangThai = ContextCompat.getColor(this, R.color.tag_text_gray),
                iconRes = R.drawable.ic_users_group,
                bgIconRes = R.drawable.bg_pill_blue,
                xp = 80,
                drl = 8,
                tagPhuText = null,
                tienDoText = "Hoàn tất điểm danh 100%",
                tienDoPhanTram = "Xem tổng kết",
                progress = 100
            )
        )

        b.rvNhiemVuKhoa.layoutManager = LinearLayoutManager(this)
        b.rvNhiemVuKhoa.adapter = QuestKhoaAdapter(ds) { q ->
            Toast.makeText(this, "Chọn: ${q.tieuDe}", Toast.LENGTH_SHORT).show()
        }
    }
}
