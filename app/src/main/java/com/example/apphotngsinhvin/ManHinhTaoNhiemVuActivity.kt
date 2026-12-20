package com.example.apphotngsinhvin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhTaoNhiemVuBinding

class ManHinhTaoNhiemVuActivity : AppCompatActivity() {

    private lateinit var b: ManHinhTaoNhiemVuBinding
    private var loaiHoatDongChon = "Học thuật"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhTaoNhiemVuBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnQuayLai.setOnClickListener { finish() }

        khoiTaoDanhSachLoaiHoatDong()
        khoiTaoDanhSachTieuChi()

        b.btnPhatHanh.setOnClickListener {
            val tenNv = b.etTenNhiemVu.text.toString().trim()
            val tenHienThi = if (tenNv.isNotEmpty()) tenNv else "Nhiệm vụ mới"
            val xp = b.edtDiemXP.text.toString().trim().toIntOrNull() ?: 50
            val drl = b.edtDiemDRL.text.toString().trim().toIntOrNull() ?: 5
            val db = LocalDatabaseHelper(this).writableDatabase
            val cv = android.content.ContentValues().apply {
                put("QuestCode", "Q-${System.currentTimeMillis() % 1000}")
                put("Title", tenHienThi)
                put("Description", "Nhiệm vụ do Ban Chủ Nhiệm Khoa phát hành. Sinh viên tham gia đúng giờ và nộp minh chứng để nhận điểm thưởng.")
                put("Category", loaiHoatDongChon)
                put("Organizer", "Khoa CNTT")
                put("RewardXP", xp)
                put("RewardTrainingPoints", drl)
                put("StartTime", "Hôm nay")
                put("Location", "Hội trường")
                put("Status", "DangMoDangKy")
            }
            db.insert(LocalDatabaseHelper.TABLE_QUESTS, null, cv)
            db.close()
            Toast.makeText(this, "🚀 Đã phê duyệt & phát hành: $tenHienThi", Toast.LENGTH_LONG).show()
            finish()
        }

        b.btnLuuNhap.setOnClickListener {
            Toast.makeText(this, "💾 Đã lưu bản nháp nhiệm vụ!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun khoiTaoDanhSachLoaiHoatDong() {
        val dsLoai = listOf(
            LoaiHoatDong(1, "Học thuật", daChon = true),
            LoaiHoatDong(2, "Tình nguyện", daChon = false),
            LoaiHoatDong(3, "CLB - Đoàn", daChon = false),
            LoaiHoatDong(4, "Thể thao", daChon = false),
            LoaiHoatDong(5, "Hội thảo kỹ năng", daChon = false),
            LoaiHoatDong(6, "Nghiên cứu KH", daChon = false)
        )

        b.rvLoaiHoatDong.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        b.rvLoaiHoatDong.adapter = LoaiHoatDongAdapter(dsLoai) { loai ->
            loaiHoatDongChon = loai.tenLoai
            Toast.makeText(this, "Đã chọn loại: ${loai.tenLoai}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun khoiTaoDanhSachTieuChi() {
        val dsTieuChi = listOf(
            TieuChiNhiemVu(
                id = 1,
                tenTieuChi = "Quét mã QR Check-in",
                moTa = "Tự động đối soát GPS & QR hội trường",
                batBuoc = true,
                iconRes = R.drawable.ic_qr_code,
                daChon = true
            ),
            TieuChiNhiemVu(
                id = 2,
                tenTieuChi = "Làm Quiz Mini cuối buổi",
                moTa = "Đạt điểm >= 50% bài kiểm tra trắc nghiệm",
                batBuoc = true,
                iconRes = R.drawable.ic_screen_code,
                daChon = true
            ),
            TieuChiNhiemVu(
                id = 3,
                tenTieuChi = "Nộp ảnh chụp minh chứng",
                moTa = "Ảnh chụp rõ mặt tại sự kiện kèm thẻ sinh viên",
                batBuoc = false,
                iconRes = R.drawable.ic_shield_check,
                daChon = true
            ),
            TieuChiNhiemVu(
                id = 4,
                tenTieuChi = "Khảo sát đánh giá sau buổi",
                moTa = "Form khảo sát đóng góp ý kiến nâng cao chất lượng",
                batBuoc = false,
                iconRes = R.drawable.ic_calendar_event,
                daChon = false
            )
        )

        val capNhatSoLuong = {
            val soLuongDaChon = dsTieuChi.count { it.daChon }
            b.tvSoLuongTieuChi.text = "$soLuongDaChon Tiêu chí đã bật"
        }

        b.rvTieuChi.layoutManager = LinearLayoutManager(this)
        b.rvTieuChi.adapter = TieuChiNhiemVuAdapter(dsTieuChi) { tieuChi ->
            capNhatSoLuong()
            val trangThai = if (tieuChi.daChon) "bật" else "tắt"
            Toast.makeText(this, "Đã $trangThai: ${tieuChi.tenTieuChi}", Toast.LENGTH_SHORT).show()
        }
        capNhatSoLuong()
    }
}
