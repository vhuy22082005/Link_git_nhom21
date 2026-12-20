package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhDangNhapBinding

class ManHinhDangNhapActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDangNhapBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!LocalDatabaseHelper.daResetKhoiDong) {
            LocalDatabaseHelper.daResetKhoiDong = true
            SessionManager.logout(this)
            deleteDatabase("CampusQuestLocal.db")
        }
        b = ManHinhDangNhapBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnDangNhap.setOnClickListener {
            val user = b.edtUsername.text.toString().trim()
            val pass = b.edtPassword.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ mã sinh viên và mật khẩu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dbHelper = LocalDatabaseHelper(this)
            if (dbHelper.kiemTraDangNhap(user, pass)) {
                SessionManager.saveUser(this, user)
                Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Sai mã sinh viên hoặc mật khẩu!", Toast.LENGTH_SHORT).show()
            }
        }

        b.tvChuyenDangKy.setOnClickListener {
            startActivity(Intent(this, ManHinhDangKyActivity::class.java))
        }

        b.tabChuNhiemKhoa.setOnClickListener {
            startActivity(Intent(this, ManHinhDangNhapKhoaActivity::class.java))
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
            finish()
        }
    }
}
