package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhDoiQuaBinding

class ManHinhDoiQuaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhDoiQuaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhDoiQuaBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.rvDoiQua.layoutManager = GridLayoutManager(this, 2)
        loadDataTuDatabase()

        b.tabNhiemVu.setOnClickListener {
            startActivity(Intent(this, ManHinhNhiemVuActivity::class.java))
        }

        b.tabSuKien.setOnClickListener {
            startActivity(Intent(this, ManHinhSuKienActivity::class.java))
        }

        b.tabThanhTich.setOnClickListener {
            startActivity(Intent(this, ManHinhCaNhanActivity::class.java))
        }

        b.tabDoiQua.setOnClickListener {
            startActivity(Intent(this, ManHinhLichSuDoiQuaActivity::class.java))
        }

        b.btnLichSuDoiDauTrang.setOnClickListener {
            startActivity(Intent(this, ManHinhLichSuDoiQuaActivity::class.java))
        }

        b.tabTatCa.setOnClickListener { capNhatTabLoc(b.tabTatCa); loadDataTuDatabase("Tất cả") }
        b.tabVoucher.setOnClickListener { capNhatTabLoc(b.tabVoucher); loadDataTuDatabase("Voucher") }
        b.tabQuaCampus.setOnClickListener { capNhatTabLoc(b.tabQuaCampus); loadDataTuDatabase("Campus") }
    }

    private fun capNhatTabLoc(selected: android.widget.TextView) {
        val tabs = listOf(b.tabTatCa, b.tabVoucher, b.tabQuaCampus)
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

            // 1. User Info
            val username = SessionManager.getUser(this)
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = ?", arrayOf(username))
            if (userCursor.moveToFirst()) {
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                val level = userCursor.getInt(userCursor.getColumnIndexOrThrow("Level"))
                b.tvTotalXP.text = "$xp"
                b.tvAvailableXP.text = "$xp"
                b.tvUserRoleBadge.text = "CẤP 5 • SINH VIÊN"
            }
            userCursor.close()

            // 2. Danh sách Quà tặng
            val dsQua = mutableListOf<QuaTang>()
            val rewardCursor = when (filter) {
                "Voucher" -> db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_REWARDS} WHERE Category LIKE '%Voucher%' OR Category LIKE '%Vé%'", null)
                "Campus" -> db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_REWARDS} WHERE Category LIKE '%Campus%' OR Category LIKE '%Merch%'", null)
                else -> db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_REWARDS}", null)
            }
            while (rewardCursor.moveToNext()) {
                val id = rewardCursor.getLong(rewardCursor.getColumnIndexOrThrow("RewardID"))
                val name = rewardCursor.getString(rewardCursor.getColumnIndexOrThrow("RewardName"))
                val desc = rewardCursor.getString(rewardCursor.getColumnIndexOrThrow("Description"))
                val xp = rewardCursor.getInt(rewardCursor.getColumnIndexOrThrow("XPCost"))
                val stock = rewardCursor.getInt(rewardCursor.getColumnIndexOrThrow("StockQuantity"))
                val category = rewardCursor.getString(rewardCursor.getColumnIndexOrThrow("Category"))

                val imgRes = when {
                    name.contains("Áo", ignoreCase = true) -> R.drawable.img_ao_polo
                    name.contains("Bình", ignoreCase = true) -> R.drawable.img_binh_giu_nhiet
                    name.contains("Highlands", ignoreCase = true) -> R.drawable.img_cafe_highlands
                    name.contains("KFC", ignoreCase = true) -> R.drawable.img_kfc_chicken
                    name.contains("Balo", ignoreCase = true) -> R.drawable.img_balo_campus
                    else -> R.drawable.img_cgv_ticket
                }
                dsQua.add(QuaTang(id, name, desc, xp, stock, category, imgRes))
            }
            rewardCursor.close()
            db.close()

            b.rvDoiQua.adapter = QuaTangAdapter(
                dsQua,
                onItemClick = { qua -> moManHinhXacNhan(qua.tenQua) },
                onDoiClick = { qua -> moManHinhXacNhan(qua.tenQua) }
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun moManHinhXacNhan(tenQua: String) {
        val intent = Intent(this, ManHinhXacNhanDoiQuaActivity::class.java)
        intent.putExtra("TEN_QUA", tenQua)
        startActivity(intent)
    }
}
