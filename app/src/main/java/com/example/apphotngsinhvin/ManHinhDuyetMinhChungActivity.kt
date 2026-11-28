package com.example.apphotngsinhvin

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhDuyetMinhChungBinding

class ManHinhDuyetMinhChungActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDuyetMinhChungBinding
    private lateinit var adapter: MinhChungAdapter
    private var demChoDuyet = 48
    private var demDaDuyet = 142

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhDuyetMinhChungBinding.inflate(layoutInflater)
        setContentView(b.root)

        caiDatBottomNav()
        khoiTaoDanhSachMinhChung()

        b.btnDongBanner.setOnClickListener { b.bannerThanhCong.visibility = View.GONE }
        b.bannerThanhCong.setOnClickListener { b.bannerThanhCong.visibility = View.GONE }

        b.btnDuyetTatCa.setOnClickListener {
            Toast.makeText(this, "Đã duyệt cả 28 hồ sơ!", Toast.LENGTH_SHORT).show()
        }

        b.btnQuetQR.setOnClickListener {
            Toast.makeText(this, "Mở máy quét QR Thẻ SV...", Toast.LENGTH_SHORT).show()
        }

        b.btnRefresh.setOnClickListener {
            Toast.makeText(this, "Đang làm mới danh sách...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun caiDatBottomNav() {
        val mauActive = ContextCompat.getColor(this, R.color.primary)
        b.bottomNav.ivDuyetDiem.imageTintList = ColorStateList.valueOf(mauActive)
        b.bottomNav.tvDuyetDiem.setTextColor(mauActive)
        b.bottomNav.tvDuyetDiem.typeface = android.graphics.Typeface.DEFAULT_BOLD

        b.bottomNav.tabTongQuan.setOnClickListener {
            startActivity(Intent(this, ManHinhTongQuanKhoaActivity::class.java).apply {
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

    private fun khoiTaoDanhSachMinhChung() {
        val ds = mutableListOf(
            MinhChung(
                id = "1",
                hoTen = "Nguyễn Doãn Vinh Huy",
                mssvLop = "2024CQ089 • CNTT K24",
                gio = "15:42",
                avatarRes = R.drawable.img_user_avatar,
                kieu = KieuMinhChung.QR_QUIZ,
                xp = 50,
                drl = 5,
                huyHieu = "Huy hiệu Học hỏi",
                gioCheckin = "Hợp lệ lúc 14:02",
                diemQuiz = "Điểm: 5/5 (Tối đa)"
            ),
            MinhChung(
                id = "2",
                hoTen = "Trần Phương Uyên",
                mssvLop = "2024CQ012 • CNTT K24",
                gio = "15:30",
                avatarRes = R.drawable.img_avatar_nu_sinh_vien,
                kieu = KieuMinhChung.ANH_GPS,
                xp = 50,
                drl = 5,
                viTriHangGhe = "Check-in hàng ghế B1",
                gpsStatus = "Khớp GPS Tòa nhà A2 (Bán kính 12m)",
                thietBi = "Thiết bị: iPhone 14 Pro",
                hinhAnhRes = R.drawable.img_speaker
            ),
            MinhChung(
                id = "3",
                hoTen = "Đỗ Hoàng Nam",
                mssvLop = "2023CQ105 • CNTT K23",
                gio = "14:15",
                avatarRes = R.drawable.img_avatar_nam_sinh_vien_2,
                kieu = KieuMinhChung.BTC_DONG_GOP,
                xp = 80,
                drl = 8,
                huyHieu = "Cống hiến Khoa",
                tieuDeBtc = "Hỗ trợ kỹ thuật & Âm thanh Hội trường",
                moTaBtc = "Có xác nhận từ Chủ nhiệm CLB GDSC.\nĐề xuất nhân hệ số thưởng 1.6x cho BTC.",
                heSoBtc = "Hệ số x1.6"
            )
        )

        adapter = MinhChungAdapter(
            ds = ds,
            onDuyet = { item, pos ->
                item.daDuyet = true
                adapter.notifyItemChanged(pos)

                b.tvBannerNoiDung.text = "Đã duyệt thành công cho ${item.hoTen}\n+${item.xp} XP, +${item.drl} ĐRL đã được cộng vào tài khoản"
                b.bannerThanhCong.visibility = View.VISIBLE

                demChoDuyet--
                demDaDuyet++
                capNhatSoLieu()
            },
            onTuChoi = { item, pos ->
                Toast.makeText(this, "Đã từ chối minh chứng của ${item.hoTen}", Toast.LENGTH_SHORT).show()
                ds.removeAt(pos)
                adapter.notifyItemRemoved(pos)
                demChoDuyet--
                capNhatSoLieu()
            }
        )

        b.rvMinhChung.layoutManager = LinearLayoutManager(this)
        b.rvMinhChung.adapter = adapter
    }

    private fun capNhatSoLieu() {
        b.tvBadgeChoDuyet.text = "$demChoDuyet Chờ\nDuyệt"
        b.tabChoDuyet.text = "Chờ duyệt  $demChoDuyet"
        b.tabDaDuyet.text = "Đã duyệt  $demDaDuyet"
        b.tvDaDuyetStats.text = "Đã duyệt: $demDaDuyet/190 SV"
    }
}
