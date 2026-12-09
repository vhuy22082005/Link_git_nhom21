package com.example.apphotngsinhvin

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhNopMinhChungThanhCongBinding

class ManHinhNopMinhChungThanhCongActivity : AppCompatActivity() {

    private lateinit var b: ManHinhNopMinhChungThanhCongBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhNopMinhChungThanhCongBinding.inflate(layoutInflater)
        setContentView(b.root)

        val maDon = intent.getStringExtra("MA_DON") ?: "#MC-2024-8902"
        b.tvMaDon.text = if (maDon.startsWith("#")) maDon else "#$maDon"
        val tenQuest = intent.getStringExtra("TEN_QUEST")
        if (!tenQuest.isNullOrEmpty()) {
            b.tvQuestTitle.text = tenQuest
        }

        val now = java.util.Date()
        val sdfFull = java.text.SimpleDateFormat("HH:mm:ss • dd/MM/yyyy", java.util.Locale.getDefault())
        val sdfGio = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault())
        b.tvThoiGianNop.text = sdfFull.format(now)
        b.tvHoanTatLuc.text = "Hoàn tất lúc ${sdfGio.format(now)}"

        b.btnQuayLai.setOnClickListener { finish() }

        b.btnSaoChep.setOnClickListener {
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Mã biên nhận hồ sơ", b.tvMaDon.text)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, "Đã sao chép mã biên nhận: ${b.tvMaDon.text}", Toast.LENGTH_SHORT).show()
        }

        b.btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Minh chứng nhiệm vụ")
                putExtra(Intent.EXTRA_TEXT, "Tôi đã nộp thành công minh chứng nhiệm vụ Campus Quest! Mã biên nhận: ${b.tvMaDon.text}")
            }
            startActivity(Intent.createChooser(shareIntent, "Chia sẻ biên nhận"))
        }

        b.btnMore.setOnClickListener {
            Toast.makeText(this, "Tùy chọn khác...", Toast.LENGTH_SHORT).show()
        }

        b.btnXacNhan.setOnClickListener {
            Toast.makeText(this, "Đã xác nhận nộp hồ sơ!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }

        b.btnTrangChu.setOnClickListener {
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }

        b.btnQuestKhac.setOnClickListener {
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }
    }
}
