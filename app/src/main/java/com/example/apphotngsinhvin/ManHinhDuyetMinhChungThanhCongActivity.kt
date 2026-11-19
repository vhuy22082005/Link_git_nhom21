package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhDuyetMinhChungThanhCongBinding

class ManHinhDuyetMinhChungThanhCongActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDuyetMinhChungThanhCongBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhDuyetMinhChungThanhCongBinding.inflate(layoutInflater)
        setContentView(b.root)

        val tenSv = intent.getStringExtra("TEN_SV") ?: "Sinh viên"
        Toast.makeText(this, "Đã duyệt thành công cho: $tenSv", Toast.LENGTH_SHORT).show()

        b.btnQuayLai.setOnClickListener {
            val intent = Intent(this, ManHinhTongQuanKhoaActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
