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
    }

    private fun loadDataTuDatabase() {
        try {
            val dbHelper = LocalDatabaseHelper(this)
            val db = dbHelper.readableDatabase

            // 1. User Info
            val userCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = '2024CQ089'", null)
            if (userCursor.moveToFirst()) {
                val xp = userCursor.getInt(userCursor.getColumnIndexOrThrow("TotalXP"))
                val level = userCursor.getInt(userCursor.getColumnIndexOrThrow("Level"))
                b.tvTotalXP.text = "$xp"
                b.tvAvailableXP.text = "$xp"
                b.tvUserRoleBadge.text = "CẤP $level • SINH VIÊN"
            }
            userCursor.close()

            // 2. Danh sách Quà tặng
            val dsQua = mutableListOf<QuaTang>()
            val rewardCursor = db.rawQuery("SELECT * FROM ${LocalDatabaseHelper.TABLE_REWARDS}", null)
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
                    name.contains("Highlands", ignoreCase = true) -> R.drawable.ic_burger
                    else -> R.drawable.ic_movie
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
