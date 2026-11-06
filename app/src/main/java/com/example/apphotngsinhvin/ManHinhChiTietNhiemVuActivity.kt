package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhChiTietNhiemVuBinding

class ManHinhChiTietNhiemVuActivity : AppCompatActivity() {

    private lateinit var b: ManHinhChiTietNhiemVuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhChiTietNhiemVuBinding.inflate(layoutInflater)
        setContentView(b.root)

        val tenQuest = intent.getStringExtra("TEN_QUEST") ?: "Workshop Android Cơ Bản & Di Động"
        loadDataTuDatabase(tenQuest)

        b.btnQuayLai.setOnClickListener { finish() }

        b.btnDiemDanhNgay.setOnClickListener {
            val intent = Intent(this, ManHinhNopMinhChungActivity::class.java)
            intent.putExtra("MA_QUEST", "QUEST-204")
            startActivity(intent)
        }
    }

    private fun loadDataTuDatabase(tenQuest: String) {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            // 1. Tải User XP
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = '2024CQ089'", null)
            if (userCursor.moveToFirst()) {
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                b.tvUserTotalXP.text = "$xp"
            }
            userCursor.close()

            // 2. Tải Quest Detail
            val questCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS} WHERE Title LIKE ? OR QuestCode = '#QUEST-204' LIMIT 1", arrayOf("%$tenQuest%"))
            if (questCursor.moveToFirst()) {
                val code = questCursor.getString(questCursor.getColumnIndexOrThrow("QuestCode"))
                val title = questCursor.getString(questCursor.getColumnIndexOrThrow("Title"))
                val category = questCursor.getString(questCursor.getColumnIndexOrThrow("Category"))
                val organizer = questCursor.getString(questCursor.getColumnIndexOrThrow("Organizer"))
                val xp = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardXP"))
                val drl = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardTrainingPoints"))
                val time = questCursor.getString(questCursor.getColumnIndexOrThrow("StartTime"))
                val location = questCursor.getString(questCursor.getColumnIndexOrThrow("Location"))

                b.tvQuestCode.text = code
                b.tvQuestTitle.text = title
                b.tvCategory.text = "● ${category.uppercase()}"
                b.tvOrganizer.text = "👥 $organizer"
                b.tvRewardXP.text = "⭐ +$xp"
                b.tvRewardDRL.text = "✔ +$drl"
                b.tvDateDetail.text = time
                b.tvLocationDetail.text = location
                b.tvStatusTag.text = "Đang mở đăng ký"
                b.tvTimeRemaining.text = "Còn 45 phút"
                b.tvParticipants.text = "👥 84/100 Sinh viên đã tham gia"
                b.tvPercentage.text = "84%"
                b.pbParticipants.progress = 84
                b.tvGiftCount.text = "3 Phần quà"
                b.tvRewardBadgeName.text = "Học hỏi"
                b.tvTimeDetail.text = "14:00 -\n16:30"
                b.tvSubLocation.text = "Cơ sở 1"

                val dsDieuKien = listOf(
                    DieuKienNhiemVu(1, "Check-in mã QR tại cửa", "Quét mã trước khi vào hội trường để xác nhận tham dự.", daHoanThanh = false),
                    DieuKienNhiemVu(2, "Nộp bài tập mini cuối buổi", "Hoàn thành bài Quiz 5 câu trắc nghiệm trên hệ thống.", daHoanThanh = false)
                )
                val capNhatTienDo = {
                    val xong = dsDieuKien.count { it.daHoanThanh }
                    b.tvConditionProgress.text = "$xong/${dsDieuKien.size} Xong"
                }
                b.rvDieuKien.adapter = DieuKienNhiemVuAdapter(dsDieuKien) {
                    capNhatTienDo()
                }
                capNhatTienDo()

                b.tvSpeakerName.text = "ThS. Hoàng Minh Đức"
                b.tvSpeakerTitle.text = "Senior Mobile Dev @TechCorp"
            }
            questCursor.close()
            db.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
