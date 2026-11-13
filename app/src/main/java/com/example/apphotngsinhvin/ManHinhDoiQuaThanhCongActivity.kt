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
        b.tvTenQua.text = tenQua

        if (tenQua.contains("Bình", true)) {
            b.imgHinhQua.setImageResource(R.drawable.img_binh_giu_nhiet)
            b.tvSizeMau.text = "Dung tích 500ml • Màu Bạc Kim Loại"
            b.tvGiaXP.text = "-800 XP"
            b.tvXpConLai.text = "Còn lại: 650 XP"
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
            Toast.makeText(this, "Mở danh sách lịch sử đổi quà...", Toast.LENGTH_SHORT).show()
        }

        b.btnSanQuestMoi.setOnClickListener {
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }
    }
}
