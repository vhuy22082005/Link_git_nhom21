package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class ManHinhXepHangKhoaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, ManHinhSinhVienKhoaActivity::class.java))
        finish()
    }
}
