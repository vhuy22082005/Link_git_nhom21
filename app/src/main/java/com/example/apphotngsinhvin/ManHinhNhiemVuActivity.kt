package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhNhiemVuBinding

class ManHinhNhiemVuActivity : AppCompatActivity() {

    private lateinit var b: ManHinhNhiemVuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhNhiemVuBinding.inflate(layoutInflater)
        setContentView(b.root)

        loadDataTuDatabase()

        b.btnDiemDanh.setOnClickListener {
            val username = SessionManager.getUser(this)
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.writableDatabase
            db.execSQL("UPDATE ${LocalDatabaseHelper.TABLE_USERS} SET TotalXP = TotalXP + 10 WHERE Username = ?", arrayOf(username))
            loadDataTuDatabase()
            Toast.makeText(this, "Điểm danh thành công! +10 XP", Toast.LENGTH_SHORT).show()
        }

        b.tabDoiQua.setOnClickListener {
            startActivity(Intent(this, ManHinhDoiQuaActivity::class.java))
        }

        b.tabThanhTich.setOnClickListener {
            startActivity(Intent(this, ManHinhCaNhanActivity::class.java))
        }

        b.tabSuKien.setOnClickListener {
            startActivity(Intent(this, ManHinhSuKienActivity::class.java))
        }

        b.imgAvatarUser.setOnClickListener { view ->
            val popup = android.widget.PopupMenu(this, view)
            popup.menu.add("Xem thành tích")
            popup.setOnMenuItemClickListener {
                startActivity(Intent(this, ManHinhCaNhanActivity::class.java))
                true
            }
            popup.show()
        }
        b.tabTatCa.setOnClickListener { capNhatTabLoc(b.tabTatCa); loadDataTuDatabase("Tất cả") }
        b.tabHocThuat.setOnClickListener { capNhatTabLoc(b.tabHocThuat); loadDataTuDatabase("Học thuật") }
        b.tabTinhNguyen.setOnClickListener { capNhatTabLoc(b.tabTinhNguyen); loadDataTuDatabase("Tình nguyện") }
        b.tabTheThao.setOnClickListener { capNhatTabLoc(b.tabTheThao); loadDataTuDatabase("Thể thao") }
    }

    private fun capNhatTabLoc(selected: android.widget.TextView) {
        val tabs = listOf(b.tabTatCa, b.tabHocThuat, b.tabTinhNguyen, b.tabTheThao)
        for (t in tabs) {
            if (t == selected) {
                t.setBackgroundColor(android.graphics.Color.parseColor("#1D4ED8"))
                t.setTextColor(android.graphics.Color.WHITE)
            } else {
                t.setBackgroundColor(android.graphics.Color.parseColor("#F1F5F9"))
                t.setTextColor(android.graphics.Color.parseColor("#475569"))
            }
        }
    }

    override fun onResume() {
        super.onResume()
        loadDataTuDatabase()
    }

    private fun loadDataTuDatabase(filter: String = "Tất cả") {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            // 1. Tải thông tin Người dùng hiện tại
            val username = SessionManager.getUser(this)
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = ?", arrayOf(username))
            if (userCursor.moveToFirst()) {
                val name = userCursor.getString(userCursor.getColumnIndexOrThrow("FullName"))
                val mssv = userCursor.getString(userCursor.getColumnIndexOrThrow("Class"))
                val faculty = userCursor.getString(userCursor.getColumnIndexOrThrow("Faculty"))
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                val level = userCursor.getInt(userCursor.getColumnIndexOrThrow("Level"))

                b.tvGreetingName.text = "Chào ${name.split(" ").last()}! 👋"
                b.tvUserInfo.text = "$mssv • $faculty"
                b.tvTotalXP.text = "$xp XP"
                b.tvLevel.text = "LV 5"
                b.tvUserRankTitle.text = "Cấp 5: Sinh Viên Tích Cực"
                b.tvXpProgress.text = "$xp / 2,000 XP"
                b.pbXpProgress.progress = xp
            }
            userCursor.close()

            // 2. Tải danh sách Nhiệm vụ động qua RecyclerView
            val orderClause = "ORDER BY CASE WHEN QuestID > 5 THEN 0 ELSE 1 END, CASE WHEN QuestID > 5 THEN -QuestID ELSE QuestID END ASC"
            val questCursor = if (filter == "Tất cả") {
                db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS} $orderClause", null)
            } else {
                db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS} WHERE Category LIKE ? $orderClause", arrayOf("%$filter%"))
            }
            val dsNhiemVu = mutableListOf<NhiemVuSinhVien>()
            while (questCursor.moveToNext()) {
                val qCode = questCursor.getString(questCursor.getColumnIndexOrThrow("QuestCode"))
                val qStatus = if (dbHelper.daThamGiaHoatDong(username, qCode)) "Đã tham gia" else questCursor.getString(questCursor.getColumnIndexOrThrow("Status"))
                dsNhiemVu.add(
                    NhiemVuSinhVien(
                        id = questCursor.getLong(questCursor.getColumnIndexOrThrow("QuestID")),
                        maQuest = qCode,
                        tenNhiemVu = questCursor.getString(questCursor.getColumnIndexOrThrow("Title")),
                        organizer = questCursor.getString(questCursor.getColumnIndexOrThrow("Organizer")),
                        rewardXP = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardXP")),
                        rewardDRL = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardTrainingPoints")),
                        startTime = questCursor.getString(questCursor.getColumnIndexOrThrow("StartTime")),
                        location = questCursor.getString(questCursor.getColumnIndexOrThrow("Location")),
                        category = questCursor.getString(questCursor.getColumnIndexOrThrow("Category")),
                        status = qStatus
                    )
                )
            }
            questCursor.close()

            val moChiTietNhiemVu = { q: NhiemVuSinhVien ->
                val intent = Intent(this, ManHinhChiTietNhiemVuActivity::class.java)
                intent.putExtra("TEN_QUEST", q.tenNhiemVu)
                startActivity(intent)
            }

            b.rvNhiemVu.layoutManager = LinearLayoutManager(this)
            b.rvNhiemVu.adapter = NhiemVuSinhVienAdapter(
                dsNhiemVu = dsNhiemVu,
                onItemClick = moChiTietNhiemVu,
                onActionClick = moChiTietNhiemVu
            )

            // 3. Tải Top 3 Bảng Xếp Hạng
            val topCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} ORDER BY TotalXP DESC LIMIT 3", null)
            var topRank = 1
            while (topCursor.moveToNext()) {
                val name = topCursor.getString(topCursor.getColumnIndexOrThrow("FullName"))
                val xp = topCursor.getInt(topCursor.getColumnIndexOrThrow("TotalXP"))

                when (topRank) {
                    1 -> {
                        b.tvTop1Name.text = name
                        b.tvTop1XP.text = "$xp XP"
                        b.ivTop1Avatar.setImageResource(R.drawable.img_avatar_nam_sinh_vien_1)
                    }
                    2 -> {
                        b.tvTop2Name.text = name
                        b.tvTop2XP.text = "$xp XP"
                        b.ivTop2Avatar.setImageResource(R.drawable.img_avatar_nu_sinh_vien)
                    }
                    3 -> {
                        b.tvTop3Name.text = name
                        b.tvTop3XP.text = "$xp XP"
                        b.ivTop3Avatar.setImageResource(R.drawable.img_avatar_nam_sinh_vien_2)
                    }
                }
                topRank++
            }
            topCursor.close()

            db.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
