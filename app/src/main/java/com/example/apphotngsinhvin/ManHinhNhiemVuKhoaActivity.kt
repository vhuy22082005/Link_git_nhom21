package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhNhiemVuKhoaBinding

class ManHinhNhiemVuKhoaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhNhiemVuKhoaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhNhiemVuKhoaBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.rvNhiemVuKhoa.layoutManager = LinearLayoutManager(this)
        b.tvQuayLaiNhiemVuKhoa.setOnClickListener { finish() }
        b.tvTaoMoiNhiemVuKhoa.setOnClickListener {
            startActivity(Intent(this, ManHinhTaoNhiemVuActivity::class.java))
        }
    }
}
