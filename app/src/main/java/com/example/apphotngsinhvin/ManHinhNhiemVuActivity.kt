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
    }

    private fun loadDataTuDatabase() {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            // 1. Tải thông tin Người dùng (User 1)
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = '2024CQ089'", null)
            if (userCursor.moveToFirst()) {
                val name = userCursor.getString(userCursor.getColumnIndexOrThrow("FullName"))
                val mssv = userCursor.getString(userCursor.getColumnIndexOrThrow("Class"))
                val faculty = userCursor.getString(userCursor.getColumnIndexOrThrow("Faculty"))
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                val level = userCursor.getInt(userCursor.getColumnIndexOrThrow("Level"))

                b.tvGreetingName.text = "Chào ${name.split(" ").last()}! 👋"
                b.tvUserInfo.text = "$mssv • $faculty"
                b.tvTotalXP.text = "$xp XP"
                b.tvLevel.text = "LV $level"
                b.tvUserRankTitle.text = "Cấp $level: Sinh Viên Tích Cực"
                b.tvXpProgress.text = "$xp / 2,000 XP"
                b.pbXpProgress.progress = xp
            }
            userCursor.close()

            // 2. Tải danh sách Nhiệm vụ động qua RecyclerView
            val questCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS}", null)
            val dsNhiemVu = mutableListOf<NhiemVuSinhVien>()
            while (questCursor.moveToNext()) {
                dsNhiemVu.add(
                    NhiemVuSinhVien(
                        id = questCursor.getLong(questCursor.getColumnIndexOrThrow("QuestID")),
                        maQuest = questCursor.getString(questCursor.getColumnIndexOrThrow("QuestCode")),
                        tenNhiemVu = questCursor.getString(questCursor.getColumnIndexOrThrow("Title")),
                        organizer = questCursor.getString(questCursor.getColumnIndexOrThrow("Organizer")),
                        rewardXP = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardXP")),
                        rewardDRL = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardTrainingPoints")),
                        startTime = questCursor.getString(questCursor.getColumnIndexOrThrow("StartTime")),
                        location = questCursor.getString(questCursor.getColumnIndexOrThrow("Location")),
                        category = questCursor.getString(questCursor.getColumnIndexOrThrow("Category")),
                        status = questCursor.getString(questCursor.getColumnIndexOrThrow("Status"))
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
