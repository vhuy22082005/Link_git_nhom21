package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhNopMinhChungBinding

class ManHinhNopMinhChungActivity : AppCompatActivity() {

    private lateinit var b: ManHinhNopMinhChungBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhNopMinhChungBinding.inflate(layoutInflater)
        setContentView(b.root)

        val maQuest = intent.getStringExtra("MA_QUEST") ?: "QUEST-204"
        loadDataTuDatabase(maQuest)

        val dsAnh = mutableListOf(
            AnhMinhChung(1, R.drawable.img_user_avatar, "✔ Hội trường C1"),
            AnhMinhChung(2, R.drawable.img_speaker, "<> Sản phẩm demo")
        )
        lateinit var anhAdapter: AnhMinhChungAdapter
        val capNhatSoAnh = {
            b.tvImageCount.text = "${dsAnh.size}/3 ảnh"
        }
        anhAdapter = AnhMinhChungAdapter(dsAnh) { pos ->
            dsAnh.removeAt(pos)
            anhAdapter.notifyItemRemoved(pos)
            capNhatSoAnh()
            Toast.makeText(this, "Đã xóa ảnh minh chứng", Toast.LENGTH_SHORT).show()
        }
        b.rvAnhMinhChung.adapter = anhAdapter
        capNhatSoAnh()

        b.btnThemAnh.setOnClickListener {
            if (dsAnh.size < 3) {
                dsAnh.add(AnhMinhChung(System.currentTimeMillis().toInt(), R.drawable.img_binh_giu_nhiet, "Ảnh bổ sung"))
                anhAdapter.notifyItemInserted(dsAnh.size - 1)
                capNhatSoAnh()
                Toast.makeText(this, "Đã thêm ảnh minh chứng mới", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Tối đa 3 ảnh minh chứng", Toast.LENGTH_SHORT).show()
            }
        }

        b.btnQuayLai.setOnClickListener { finish() }

        b.btnGuiMinhChung.setOnClickListener {
            val dbHelper = LocalDatabaseHelper(this)
            val username = SessionManager.getUser(this)
            val tenQuest = intent.getStringExtra("TEN_QUEST") ?: "Workshop Android Cơ Bản & Di Động"
            dbHelper.dangKyHoatDong(username, "#$maQuest", tenQuest, "Ban tổ chức", 50, 5, "Đã tham gia")
            Toast.makeText(this, "Nộp minh chứng thành công cho $maQuest (+50 XP)", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ManHinhNopMinhChungThanhCongActivity::class.java)
            intent.putExtra("MA_DON", "MC-${maQuest}")
            intent.putExtra("TEN_QUEST", tenQuest)
            startActivity(intent)
        }
    }

    private fun loadDataTuDatabase(maQuest: String) {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            val cursor = db.rawQuery(
                "SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS} WHERE QuestCode LIKE ? LIMIT 1",
                arrayOf("%$maQuest%")
            )

            if (cursor.moveToFirst()) {
                val code = cursor.getString(cursor.getColumnIndexOrThrow("QuestCode"))
                val title = cursor.getString(cursor.getColumnIndexOrThrow("Title"))
                val category = cursor.getString(cursor.getColumnIndexOrThrow("Category"))
                val organizer = cursor.getString(cursor.getColumnIndexOrThrow("Organizer"))
                val xp = cursor.getInt(cursor.getColumnIndexOrThrow("RewardXP"))
                val drl = cursor.getInt(cursor.getColumnIndexOrThrow("RewardTrainingPoints"))

                b.tvQuestCode.text = code
                b.tvQuestTitle.text = title
                b.tvCategory.text = "● ${category.uppercase()}"
                b.tvOrganizer.text = "👥 $organizer"
                b.tvRewardXP.text = "+$xp XP"
                b.tvRewardDRL.text = "• +$drl.0 ĐRL"
                b.tvDeadline.text = "Hạn: 23:59 hôm nay"
                b.tvImageCount.text = "2/3 ảnh"
                b.tvLocationStatus.text = "✔ Đã khớp vị trí"
                val now = java.util.Date()
                val sdfLoc = java.text.SimpleDateFormat("HH:mm, dd/MM", java.util.Locale.getDefault())
                b.tvLocationInfo.text = "${sdfLoc.format(now)} • Sai số ±8m"
                b.btnGuiMinhChung.text = "Nộp Minh Chứng (+$xp XP)"
            }
            cursor.close()
            db.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
