package com.example.apphotngsinhvin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhDangKyKhoaBinding

class ManHinhDangKyKhoaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDangKyKhoaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhDangKyKhoaBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnDangKyKhoa.setOnClickListener {
            val hoTen = b.edtHoTenKhoa.text.toString().trim()
            val email = b.edtEmailKhoa.text.toString().trim()
            val matKhau = b.edtMatKhauDangKyKhoa.text.toString().trim()
            if (hoTen.isEmpty() || email.isEmpty() || matKhau.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, "Đăng ký tài khoản Khoa thành công", Toast.LENGTH_SHORT).show()
            finish()
        }

        b.tvQuayLaiDangNhapKhoa.setOnClickListener {
            finish()
        }
    }
}
