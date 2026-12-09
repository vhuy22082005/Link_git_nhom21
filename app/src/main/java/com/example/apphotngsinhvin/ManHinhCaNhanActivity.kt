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

        b.tabHuyHieu.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("🏅 Huy hiệu của bạn (1/12)")
                .setMessage("• Sinh viên tích cực\n\nTham gia các hoạt động sinh viên và tích lũy điểm rèn luyện tích cực.")
                .setPositiveButton("Đóng", null)
                .show()
        }

        b.btnLichSuHoatDong.setOnClickListener {
            startActivity(Intent(this, ManHinhLichSuHoatDongActivity::class.java))
        }

        b.btnLichSuDoiQua.setOnClickListener {
            startActivity(Intent(this, ManHinhLichSuDoiQuaActivity::class.java))
        }

        b.btnDangXuat.setOnClickListener {
            SessionManager.logout(this)
            val intent = Intent(this, ManHinhDangNhapActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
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
            var currentUserXP = 0
            val username = SessionManager.getUser(this)
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = ?", arrayOf(username))
            if (userCursor.moveToFirst()) {
                val name = userCursor.getString(userCursor.getColumnIndexOrThrow("FullName"))
                val mssv = userCursor.getString(userCursor.getColumnIndexOrThrow("Class"))
                val faculty = userCursor.getString(userCursor.getColumnIndexOrThrow("Faculty"))
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                currentUserXP = xp
                val level = userCursor.getInt(userCursor.getColumnIndexOrThrow("Level"))

                b.tvFullName.text = name
                b.tvClassInfo.text = "$mssv • $faculty"
                b.tvUserTotalXP.text = "$xp"
                b.tvUserLevelTag.text = "LV 5"
                b.tvAvatarLevelBadge.text = "LV$level"
                b.tvRankBadgeTitle.text = "🏆 CẤP 5 • BẬC THẦY HOẠT ĐỘNG"
                // Đếm số nhiệm vụ đã tham gia từ SQLite
                val countCursor = db.rawQuery(
                    "SELECT COUNT(*) FROM ${LocalDatabaseHelper.TABLE_REGISTRATIONS} WHERE Username = ? AND Status = 'Đã tham gia'",
                    arrayOf(username)
                )
                var completedCount = 0
                if (countCursor.moveToFirst()) {
                    completedCount = countCursor.getInt(0)
                }
                countCursor.close()

                b.tvStatTotalXP.text = "$xp"
                b.tvStatCompleted.text = "$completedCount"
                val rankText = "--"
                b.tvStatRank.text = rankText
                b.tvUserBannerRank.text = rankText
                b.tvUserBannerName.text = "Bạn ($name) 🚀"
                b.tvUserBannerXP.text = "$xp XP"
                b.tvUserBannerSub.text = "Chỉ còn +170 XP để vươn lên Top 3!"
            }
            userCursor.close()

            // 2. Bảng xếp hạng qua RecyclerView (Chỉ Top 3)
            val topCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} ORDER BY TotalXP DESC LIMIT 3", null)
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

            val top3XP = dsTop.lastOrNull()?.xp ?: 1620
            val conThieu = top3XP - currentUserXP
            b.tvUserBannerSub.text = if (conThieu <= 0) {
                "Chúc mừng! Bạn đã lọt vào Top 3!"
            } else {
                "Chỉ còn +$conThieu XP nữa để vươn lên Top 3!"
            }

            b.rvBangXepHang.adapter = BangXepHangAdapter(dsTop) { u ->
                Toast.makeText(this, "#${u.hang} ${u.ten} (${u.xp} XP)", Toast.LENGTH_SHORT).show()
            }
            db.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
