package com.example.apphotngsinhvin

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhLichSuHoatDongBinding

class ManHinhLichSuHoatDongActivity : AppCompatActivity() {

    private lateinit var b: ManHinhLichSuHoatDongBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhLichSuHoatDongBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnQuayLai.setOnClickListener { finish() }
        b.rvLichSuHoatDong.layoutManager = LinearLayoutManager(this)

        val username = SessionManager.getUser(this)
        val db = LocalDatabaseHelper(this).readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${LocalDatabaseHelper.TABLE_REGISTRATIONS} WHERE Username = ? ORDER BY RegID DESC",
            arrayOf(username)
        )

        val ds = mutableListOf<MucLichSu>()
        while (cursor.moveToNext()) {
            val title = cursor.getString(cursor.getColumnIndexOrThrow("QuestTitle"))
            val org = cursor.getString(cursor.getColumnIndexOrThrow("Organizer"))
            val xp = cursor.getInt(cursor.getColumnIndexOrThrow("RewardXP"))
            val drl = cursor.getInt(cursor.getColumnIndexOrThrow("RewardDRL"))
            val status = cursor.getString(cursor.getColumnIndexOrThrow("Status"))
            val time = cursor.getString(cursor.getColumnIndexOrThrow("RegisteredAt"))
            ds.add(
                MucLichSu(
                    tieuDe = title,
                    phuDe = "$org • +$xp XP • +$drl ĐRL",
                    thoiGian = "Đăng ký: $time",
                    trangThai = status
                )
            )
        }
        cursor.close()

        if (ds.isEmpty()) {
            b.tvThongBaoRong.visibility = View.VISIBLE
        } else {
            b.tvThongBaoRong.visibility = View.GONE
            b.rvLichSuHoatDong.adapter = LichSuAdapter(ds)
        }
    }
}
