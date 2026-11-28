package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhCaNhanBinding

class ManHinhCaNhanActivity : AppCompatActivity() {

    private lateinit var b: ManHinhCaNhanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhCaNhanBinding.inflate(layoutInflater)
        setContentView(b.root)

        loadDataTuDatabase()

        b.btnDuaNgay.setOnClickListener {
            Toast.makeText(this, "Hoàn thành nhiệm vụ tiếp theo để vượt Top 3!", Toast.LENGTH_SHORT).show()
        }

        b.tabNhiemVu.setOnClickListener {
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }

        b.tabDoiQua.setOnClickListener {
            startActivity(Intent(this, ManHinhDoiQuaActivity::class.java))
        }

        b.tabSuKien.setOnClickListener {
            startActivity(Intent(this, ManHinhSuKienActivity::class.java))
        }
    }

    private fun loadDataTuDatabase() {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            // 1. User Info
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = '2024CQ089'", null)
            if (userCursor.moveToFirst()) {
                val name = userCursor.getString(userCursor.getColumnIndexOrThrow("FullName"))
                val mssv = userCursor.getString(userCursor.getColumnIndexOrThrow("Class"))
                val faculty = userCursor.getString(userCursor.getColumnIndexOrThrow("Faculty"))
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                val level = userCursor.getInt(userCursor.getColumnIndexOrThrow("Level"))

                b.tvFullName.text = name
                b.tvClassInfo.text = "$mssv • $faculty"
                b.tvUserTotalXP.text = "$xp"
                b.tvUserLevelTag.text = "LV $level"
                b.tvAvatarLevelBadge.text = "LV$level"
                b.tvRankBadgeTitle.text = "🏆 CẤP $level • BẬC THẦY HOẠT ĐỘNG"
                b.tvStatTotalXP.text = "$xp"
                b.tvStatCompleted.text = "18"
                b.tvStatRank.text = "#4"
                b.tvUserBannerRank.text = "#4"
                b.tvUserBannerName.text = "Bạn ($name) 🚀"
                b.tvUserBannerXP.text = "$xp XP"
                b.tvUserBannerSub.text = "Chỉ còn +170 XP để vươn lên Top 3!"
            }
            userCursor.close()

            // 2. Bảng xếp hạng qua RecyclerView
            val topCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} ORDER BY TotalXP DESC LIMIT 5", null)
            val dsTop = mutableListOf<XepHangUser>()
            var rank = 1
            while (topCursor.moveToNext()) {
                val uname = topCursor.getString(topCursor.getColumnIndexOrThrow("FullName"))
                val faculty = topCursor.getString(topCursor.getColumnIndexOrThrow("Faculty"))
                val uxp = topCursor.getInt(topCursor.getColumnIndexOrThrow("TotalXP"))
                val avatar = when {
                    uname.contains("Vinh Huy", true) -> R.drawable.img_user_avatar
                    uname.contains("Triết", true) -> R.drawable.img_avatar_nam_sinh_vien_1
                    uname.contains("Uyên", true) -> R.drawable.img_avatar_nu_sinh_vien
                    uname.contains("Nam", true) -> R.drawable.img_avatar_nam_sinh_vien_2
                    else -> R.drawable.img_avatar_nam_sinh_vien_1
                }
                dsTop.add(XepHangUser(rank, uname, faculty, uxp, avatar))
                rank++
            }
            topCursor.close()

            b.rvBangXepHang.adapter = BangXepHangAdapter(dsTop) { u ->
                Toast.makeText(this, "#${u.hang} ${u.ten} (${u.xp} XP)", Toast.LENGTH_SHORT).show()
            }
            db.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
