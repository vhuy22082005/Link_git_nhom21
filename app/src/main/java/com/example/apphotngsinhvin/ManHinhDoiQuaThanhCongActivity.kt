package com.example.apphotngsinhvin

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhDoiQuaThanhCongBinding

class ManHinhDoiQuaThanhCongActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDoiQuaThanhCongBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhDoiQuaThanhCongBinding.inflate(layoutInflater)
        setContentView(b.root)

        val tenQua = intent.getStringExtra("TEN_QUA") ?: "Áo Polo Campus Quest"
        val xpCost = intent.getIntExtra("XP_COST", 1200)
        val remainingXP = intent.getIntExtra("USER_XP_REMAINING", 300)
        val diaDiem = intent.getStringExtra("DIA_DIEM_NHAN") ?: "Tại Campus • Văn phòng Đoàn - A1"

        b.tvTenQua.text = tenQua
        b.tvGiaXP.text = "-$xpCost XP"
        b.tvXpConLai.text = "Còn lại: $remainingXP XP"
        b.tvUserTotalXP.text = "$remainingXP"

        val nowStr = java.text.SimpleDateFormat("HH:mm:ss • dd/MM/yyyy", java.util.Locale.getDefault()).format(java.util.Date())
        b.tvThoiHanNhan.text = nowStr

        val isVoucher = tenQua.contains("Highlands", true) || tenQua.contains("KFC", true) || tenQua.contains("CGV", true)
        if (isVoucher) {
            b.layoutDiaDiemNhan.visibility = android.view.View.GONE
        } else {
            b.layoutDiaDiemNhan.visibility = android.view.View.VISIBLE
            b.tvDiaDiemNhan.text = diaDiem
        }

        when {
            tenQua.contains("Bình", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_binh_giu_nhiet)
                b.tvDanhMucQua.text = "QUÀ CAMPUS"
                b.tvSizeMau.text = "Inox 304 giữ nhiệt 12h, Khắc tên"
            }
            tenQua.contains("Highlands", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_cafe_highlands)
                b.tvDanhMucQua.text = "E-VOUCHER"
                b.tvSizeMau.text = "Áp dụng toàn quốc"
            }
            tenQua.contains("KFC", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_kfc_chicken)
                b.tvDanhMucQua.text = "E-VOUCHER"
                b.tvSizeMau.text = "Áp dụng tại tất cả cửa hàng KFC"
            }
            tenQua.contains("Balo", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_balo_campus)
                b.tvDanhMucQua.text = "QUÀ CAMPUS"
                b.tvSizeMau.text = "Balo chống nước, ngăn laptop 15.6 inch"
            }
            tenQua.contains("CGV", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_cgv_ticket)
                b.tvDanhMucQua.text = "E-VOUCHER"
                b.tvSizeMau.text = "Tất cả các rạp toàn quốc"
            }
            else -> {
                b.imgHinhQua.setImageResource(R.drawable.img_ao_polo)
                b.tvDanhMucQua.text = "THỜI TRANG CAMPUS"
                b.tvSizeMau.text = "Size L • Màu Xanh Navy"
            }
        }

        b.btnQuayLai.setOnClickListener {
            finish()
        }

        b.btnSaoChep.setOnClickListener {
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Mã phiếu nhận thưởng", b.tvMaPhieu.text)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, "Đã sao chép mã phiếu: ${b.tvMaPhieu.text}", Toast.LENGTH_SHORT).show()
        }

        b.btnXacNhan.setOnClickListener {
            Toast.makeText(this, "Đã xác nhận nhận thưởng thành công!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ManHinhDoiQuaActivity::class.java))
        }

        b.btnLichSuDoi.setOnClickListener {
            startActivity(Intent(this, ManHinhLichSuDoiQuaActivity::class.java))
        }

        b.btnSanQuestMoi.setOnClickListener {
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }
    }
}
