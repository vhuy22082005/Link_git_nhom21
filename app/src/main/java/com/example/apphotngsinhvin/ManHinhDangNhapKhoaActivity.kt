package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhDangNhapKhoaBinding

class ManHinhDangNhapKhoaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDangNhapKhoaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!LocalDatabaseHelper.daResetKhoiDong) {
            LocalDatabaseHelper.daResetKhoiDong = true
            SessionManager.logout(this)
            deleteDatabase("CampusQuestLocal.db")
        }
        b = ManHinhDangNhapKhoaBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnDangNhapKhoa.setOnClickListener {
            val maKhoa = b.edtMaKhoa.text.toString().trim()
            val matKhau = b.edtMatKhauKhoa.text.toString().trim()
            if (maKhoa.isEmpty() || matKhau.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            startActivity(Intent(this, ManHinhTongQuanKhoaActivity::class.java))
            finish()
        }

        b.tvChuyenDangKyKhoa.setOnClickListener {
            startActivity(Intent(this, ManHinhDangKyKhoaActivity::class.java))
        }

        b.tabSinhVien.setOnClickListener {
            startActivity(Intent(this, ManHinhDangNhapActivity::class.java))
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
            finish()
        }
    }
}
