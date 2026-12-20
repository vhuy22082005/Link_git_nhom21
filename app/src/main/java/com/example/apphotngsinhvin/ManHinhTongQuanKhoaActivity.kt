package com.example.apphotngsinhvin

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhTongQuanKhoaBinding

class ManHinhTongQuanKhoaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhTongQuanKhoaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhTongQuanKhoaBinding.inflate(layoutInflater)
        setContentView(b.root)

        caiDatBottomNav()
        khoiTaoDanhSachQuest()

        b.flAvatar.setOnClickListener { view ->
            val popup = android.widget.PopupMenu(this, view)
            popup.menu.add("Đăng xuất / Đổi vai trò")
            popup.setOnMenuItemClickListener {
                val intent = Intent(this, ManHinhDangNhapKhoaActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
                true
            }
            popup.show()
        }

        b.btnNapQuy.setOnClickListener { Toast.makeText(this, "Mở màn hình Nạp quỹ điểm...", Toast.LENGTH_SHORT).show() }
        b.btnXuatBaoCao.setOnClickListener { Toast.makeText(this, "Đang xuất báo cáo...", Toast.LENGTH_SHORT).show() }
        b.btnXemTatCa.setOnClickListener { Toast.makeText(this, "Xem tất cả nhiệm vụ", Toast.LENGTH_SHORT).show() }
        val moTaoNhiemVu = {
            startActivity(Intent(this, ManHinhTaoNhiemVuActivity::class.java))
        }
        b.btnTaoNhiemVu.setOnClickListener { moTaoNhiemVu() }

        val moDuyetMinhChung = {
            startActivity(Intent(this, ManHinhDuyetMinhChungActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            })
        }
        b.btnDuyetBanner.setOnClickListener { moDuyetMinhChung() }
        b.cardChoDuyet.setOnClickListener { moDuyetMinhChung() }
    }

    private fun caiDatBottomNav() {
        val mauActive = ContextCompat.getColor(this, R.color.primary)
        b.bottomNav.ivTongQuan.imageTintList = ColorStateList.valueOf(mauActive)
        b.bottomNav.tvTongQuan.setTextColor(mauActive)
        b.bottomNav.tvTongQuan.typeface = android.graphics.Typeface.DEFAULT_BOLD

        b.bottomNav.tabDuyetDiem.setOnClickListener {
            startActivity(Intent(this, ManHinhDuyetMinhChungActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            })
        }
        b.bottomNav.tabQuests.setOnClickListener {
            startActivity(Intent(this, ManHinhTaoNhiemVuActivity::class.java))
        }
        b.bottomNav.tabSinhVien.setOnClickListener {
            startActivity(Intent(this, ManHinhSinhVienKhoaActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            })
        }
        b.bottomNav.tabBaoCao.setOnClickListener { startActivity(Intent(this, ManHinhSinhVienKhoaActivity::class.java)) }
    }

    override fun onResume() {
        super.onResume()
        khoiTaoDanhSachQuest()
    }

    private fun khoiTaoDanhSachQuest() {
        val ds = mutableListOf<QuestKhoa>()
        val db = LocalDatabaseHelper(this).readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_QUESTS} ORDER BY QuestID DESC", null)
        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow("QuestID"))
            val title = cursor.getString(cursor.getColumnIndexOrThrow("Title"))
            val organizer = cursor.getString(cursor.getColumnIndexOrThrow("Organizer")) ?: "Khoa CNTT"
            val xp = cursor.getInt(cursor.getColumnIndexOrThrow("RewardXP"))
            val drl = cursor.getInt(cursor.getColumnIndexOrThrow("RewardTrainingPoints"))
            val location = cursor.getString(cursor.getColumnIndexOrThrow("Location")) ?: "Hội trường"
            val timeStr = cursor.getString(cursor.getColumnIndexOrThrow("StartTime")) ?: ""
            ds.add(
                QuestKhoa(
                    maQuest = "#QUEST-$id",
                    tieuDe = title,
                    donVi = organizer,
                    trangThai = "ĐANG MỞ ĐĂNG KÝ",
                    bgTrangThaiRes = R.drawable.bg_pill_dark_green,
                    mauTextTrangThai = Color.WHITE,
                    iconRes = R.drawable.ic_screen_code,
                    bgIconRes = R.drawable.bg_pill_blue,
                    xp = xp,
                    drl = drl,
                    tagPhuText = if (timeStr.isNotEmpty()) "$location • $timeStr" else location,
                    tagPhuIconRes = R.drawable.ic_medal_award,
                    bgTagPhuRes = R.drawable.bg_pill_purple,
                    tienDoText = "",
                    tienDoPhanTram = "Đang mở",
                    progress = 60
                )
            )
        }
        cursor.close()
        db.close()

        b.rvNhiemVuKhoa.layoutManager = LinearLayoutManager(this)
        b.rvNhiemVuKhoa.adapter = QuestKhoaAdapter(ds) { q ->
            Toast.makeText(this, "Chọn: ${q.tieuDe}", Toast.LENGTH_SHORT).show()
        }
    }
}
