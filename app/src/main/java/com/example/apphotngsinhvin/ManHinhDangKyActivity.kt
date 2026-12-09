package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhDangKyBinding

class ManHinhDangKyActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDangKyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhDangKyBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnQuayLai.setOnClickListener { finish() }
        b.tvChuyenDangNhap.setOnClickListener { finish() }

        b.btnDangKy.setOnClickListener {
            val user = b.edtUsername.text.toString().trim()
            val fullName = b.edtFullName.text.toString().trim()
            val faculty = b.edtFaculty.text.toString().trim().ifEmpty { "Khoa CNTT" }
            val className = b.edtClass.text.toString().trim().ifEmpty { user }
            val pass = b.edtPassword.text.toString().trim()

            if (user.isEmpty() || fullName.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ Mã sinh viên, Họ tên và Mật khẩu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dbHelper = LocalDatabaseHelper(this)
            if (dbHelper.dangKyTaiKhoan(user, pass, fullName, faculty, className)) {
                Toast.makeText(this, "Đăng ký thành công! Vui lòng đăng nhập.", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, ManHinhDangNhapActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Mã sinh viên đã tồn tại!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
