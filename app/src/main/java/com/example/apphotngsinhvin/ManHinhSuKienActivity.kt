package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhSuKienBinding

class ManHinhSuKienActivity : AppCompatActivity() {

    private lateinit var b: ManHinhSuKienBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhSuKienBinding.inflate(layoutInflater)
        setContentView(b.root)

        val now = java.util.Date()
        val sdfThang = java.text.SimpleDateFormat("'Tháng' MM, yyyy", java.util.Locale.getDefault())
        val sdfNgay = java.text.SimpleDateFormat("dd/MM", java.util.Locale.getDefault())
        b.tvThangNam.text = sdfThang.format(now)
        b.tvHomNay.text = "📅 Hôm nay (${sdfNgay.format(now)})"

        b.rvSuKien.layoutManager = LinearLayoutManager(this)
        loadDataTuDatabase()

        b.chipTatCa.setOnClickListener { capNhatTabLoc(b.chipTatCa); loadDataTuDatabase("Tất cả") }
        b.chipHocThuat.setOnClickListener { capNhatTabLoc(b.chipHocThuat); loadDataTuDatabase("Học thuật") }
        b.chipTinhNguyen.setOnClickListener { capNhatTabLoc(b.chipTinhNguyen); loadDataTuDatabase("Tình nguyện") }
        b.chipTheThao.setOnClickListener { capNhatTabLoc(b.chipTheThao); loadDataTuDatabase("Thể thao") }

        b.tabNhiemVu.setOnClickListener {
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }

        b.tabDoiQua.setOnClickListener {
            startActivity(Intent(this, ManHinhDoiQuaActivity::class.java))
        }

        b.tabThanhTich.setOnClickListener {
            startActivity(Intent(this, ManHinhCaNhanActivity::class.java))
        }
    }

    private fun capNhatTabLoc(selected: android.widget.TextView) {
        val tabs = listOf(b.chipTatCa, b.chipHocThuat, b.chipTinhNguyen, b.chipTheThao)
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

    private fun loadDataTuDatabase(filter: String = "Tất cả") {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            // 1. User Info
            val username = SessionManager.getUser(this)
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = ?", arrayOf(username))
            if (userCursor.moveToFirst()) {
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                val level = userCursor.getInt(userCursor.getColumnIndexOrThrow("Level"))
                b.tvTotalXP.text = "$xp XP"
                b.tvUserLevel.text = "SV\nL$level"
            }
            userCursor.close()

            // 2. Events từ TABLE_QUESTS
            val dsSuKien = mutableListOf<SuKien>()
            val questCursor = if (filter == "Tất cả") {
                db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS}", null)
            } else {
                db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS} WHERE Category LIKE ?", arrayOf("%$filter%"))
            }
            var idx = 0
            while (questCursor.moveToNext()) {
                val id = questCursor.getLong(questCursor.getColumnIndexOrThrow("QuestID"))
                val title = questCursor.getString(questCursor.getColumnIndexOrThrow("Title"))
                val category = questCursor.getString(questCursor.getColumnIndexOrThrow("Category"))
                val xp = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardXP"))
                val drl = questCursor.getInt(questCursor.getColumnIndexOrThrow("RewardTrainingPoints"))
                val time = questCursor.getString(questCursor.getColumnIndexOrThrow("StartTime"))
                val location = questCursor.getString(questCursor.getColumnIndexOrThrow("Location"))

                val rewardStr = if (drl > 0) "+$xp XP • +$drl ĐRL" else "+$xp XP"
                val (statusBadge, btnText, isPrimary, iconRes) = when (idx) {
                    0 -> Quadruple("● ĐANG DIỄN RA", "Check-in QR", true, R.drawable.ic_qr_scan)
                    1 -> Quadruple("✔ Đã đăng ký (Vé #042)", "Xem vé tham gia", false, R.drawable.ic_ticket_solid)
                    else -> Quadruple("", "Xem chi tiết & Cổ vũ", false, R.drawable.ic_search_zoom)
                }

                dsSuKien.add(SuKien(id, title, category, statusBadge, rewardStr, time, location, btnText, isPrimary, iconRes))
                idx++
            }
            b.tvEventCount.text = "${dsSuKien.size} sự kiện"
            questCursor.close()
            db.close()

            val moChiTietNhiemVu = { sk: SuKien ->
                val intent = Intent(this, ManHinhChiTietNhiemVuActivity::class.java)
                intent.putExtra("TEN_QUEST", sk.title)
                startActivity(intent)
            }

            b.rvSuKien.adapter = SuKienAdapter(
                dsSuKien,
                onItemClick = { sk ->
                    moChiTietNhiemVu(sk)
                },
                onBtnClick = { sk ->
                    moChiTietNhiemVu(sk)
                }
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
}
