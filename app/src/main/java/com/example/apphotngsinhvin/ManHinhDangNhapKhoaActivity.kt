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
        b = ManHinhDangNhapKhoaBinding.inflate(layoutInflater)
        setContentView(b.root)

        val db = LocalDatabaseHelper(this).writableDatabase
        db.delete(LocalDatabaseHelper.TABLE_QUESTS, "QuestID > 5", null)
        db.close()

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
    }
}
