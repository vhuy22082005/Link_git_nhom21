package com.example.apphotngsinhvin

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhXepHangKhoaBinding

class ManHinhSinhVienKhoaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhXepHangKhoaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhXepHangKhoaBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.rvSinhVienKhoa.layoutManager = LinearLayoutManager(this)
        loadDataTuDatabase()
        setupBottomNav()

        b.btnXuatExcel.setOnClickListener {
            val sb = StringBuilder()
            sb.append("📊 BÁO CÁO TOP 3 SINH VIÊN\n")
            sb.append("Khoa CNTT • Học kỳ 1 (2026-2027)\n")
            sb.append("━━━━━━━━━━━━━━━━━━━━━━\n\n")
            sb.append("🥇 Hạng 1: Lê Minh Triết\n")
            sb.append("   • MSSV: 2021CQ001\n")
            sb.append("   • Thành tích: 2,300 XP  |  92 ĐRL\n\n")
            sb.append("🥈 Hạng 2: Trần Phương Uyên\n")
            sb.append("   • MSSV: 2024CQ012\n")
            sb.append("   • Thành tích: 1,850 XP  |  88 ĐRL\n\n")
            sb.append("🥉 Hạng 3: Đỗ Hoàng Nam\n")
            sb.append("   • MSSV: 2023CQ105\n")
            sb.append("   • Thành tích: 1,620 XP  |  85 ĐRL")
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("File: Top3_XepHang_Khoa.xlsx")
                .setMessage(sb.toString())
                .setPositiveButton("Đóng", null)
                .show()
        }
        b.btnGuiThongBao.setOnClickListener {
            Toast.makeText(this, "Đã gửi thông báo khích lệ", Toast.LENGTH_SHORT).show()
        }

        b.btnDangXuatKhoa.setOnClickListener {
            val intent = Intent(this, ManHinhDangNhapKhoaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun loadDataTuDatabase() {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            // 1. Top 3 Bục vinh danh
            val topCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username != '2024CQ089' ORDER BY TotalXP DESC LIMIT 3", null)
            var podiumRank = 1
            while (topCursor.moveToNext()) {
                val name = topCursor.getString(topCursor.getColumnIndexOrThrow("FullName"))
                val xp = topCursor.getInt(topCursor.getColumnIndexOrThrow("TotalXP"))
                val drl = topCursor.getInt(topCursor.getColumnIndexOrThrow("TrainingPoints"))
                val className = topCursor.getString(topCursor.getColumnIndexOrThrow("Class"))
                val shortName = name.split(" ").let { parts ->
                    if (parts.size >= 2) "${parts.first()} ${parts.last()}" else name
                }
                when (podiumRank) {
                    1 -> {
                        b.tvPodiumTop1Name.text = name
                        b.tvPodiumTop1XP.text = "$xp XP"
                        b.tvPodiumTop1Info.text = "$className\n$drl ĐRL"
                    }
                    2 -> {
                        b.tvPodiumTop2Name.text = shortName
                        b.tvPodiumTop2XP.text = "$xp XP"
                        b.tvPodiumTop2Info.text = "$className\n$drl ĐRL"
                    }
                    3 -> {
                        b.tvPodiumTop3Name.text = shortName
                        b.tvPodiumTop3XP.text = "$xp XP"
                        b.tvPodiumTop3Info.text = "$className\n$drl ĐRL"
                    }
                }
                podiumRank++
            }
            topCursor.close()

            // 2. Danh sách theo dõi (Tất cả sinh viên)
            val dsSinhVien = mutableListOf<SinhVienKhoa>()
            val allCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username != '2024CQ089' ORDER BY TotalXP DESC LIMIT 3", null)
            var r = 1
            while (allCursor.moveToNext()) {
                val id = allCursor.getLong(allCursor.getColumnIndexOrThrow("UserID"))
                val username = allCursor.getString(allCursor.getColumnIndexOrThrow("Username"))
                val name = allCursor.getString(allCursor.getColumnIndexOrThrow("FullName"))
                val faculty = allCursor.getString(allCursor.getColumnIndexOrThrow("Faculty"))
                val className = allCursor.getString(allCursor.getColumnIndexOrThrow("Class"))
                val xp = allCursor.getInt(allCursor.getColumnIndexOrThrow("TotalXP"))
                val drl = allCursor.getInt(allCursor.getColumnIndexOrThrow("TrainingPoints"))

                dsSinhVien.add(SinhVienKhoa(id, r, name, username, faculty, className, xp, drl))
                r++
            }
            allCursor.close()
            db.close()

            b.tvTotalRecords.text = "${dsSinhVien.size} hồ sơ"
            b.rvSinhVienKhoa.adapter = SinhVienKhoaAdapter(
                dsSinhVien,
                onCongDiemClick = { sv ->
                    Toast.makeText(this, "Đã cộng điểm cho ${sv.name}", Toast.LENGTH_SHORT).show()
                },
                onItemClick = { sv ->
                    Toast.makeText(this, "Hồ sơ: ${sv.name} (${sv.username})", Toast.LENGTH_SHORT).show()
                }
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setupBottomNav() {
        b.bottomNav.ivSinhVien.setColorFilter(Color.parseColor("#1A56DB"))
        b.bottomNav.tvSinhVien.setTextColor(Color.parseColor("#1A56DB"))
        b.bottomNav.tvSinhVien.setTypeface(null, Typeface.BOLD)

        b.bottomNav.tabTongQuan.setOnClickListener {
            startActivity(Intent(this, ManHinhTongQuanKhoaActivity::class.java))
        }
        b.bottomNav.tabDuyetDiem.setOnClickListener {
            startActivity(Intent(this, ManHinhDuyetMinhChungActivity::class.java))
        }
        b.bottomNav.tabQuests.setOnClickListener {
            startActivity(Intent(this, ManHinhTaoNhiemVuActivity::class.java))
        }
        b.bottomNav.tabSinhVien.setOnClickListener {
            Toast.makeText(this, "Bạn đang ở trang Sinh viên", Toast.LENGTH_SHORT).show()
        }
        b.bottomNav.tabBaoCao.setOnClickListener {
            Toast.makeText(this, "Mục Báo cáo đang cập nhật", Toast.LENGTH_SHORT).show()
        }
    }
}
