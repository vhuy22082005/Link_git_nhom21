package com.example.apphotngsinhvin

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhLichSuDoiQuaBinding

class ManHinhLichSuDoiQuaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhLichSuDoiQuaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhLichSuDoiQuaBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnQuayLai.setOnClickListener { finish() }
        b.rvLichSuDoiQua.layoutManager = LinearLayoutManager(this)

        val username = SessionManager.getUser(this)
        val db = LocalDatabaseHelper(this).readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${LocalDatabaseHelper.TABLE_REWARD_HISTORY} WHERE Username = ? ORDER BY HistoryID DESC",
            arrayOf(username)
        )

        val ds = mutableListOf<MucLichSu>()
        while (cursor.moveToNext()) {
            val name = cursor.getString(cursor.getColumnIndexOrThrow("RewardName"))
            val xpCost = cursor.getInt(cursor.getColumnIndexOrThrow("XPCost"))
            val status = cursor.getString(cursor.getColumnIndexOrThrow("Status"))
            val time = cursor.getString(cursor.getColumnIndexOrThrow("RedeemedAt"))
            ds.add(
                MucLichSu(
                    tieuDe = name,
                    phuDe = "Đã sử dụng: -$xpCost XP",
                    thoiGian = "Thời gian: $time",
                    trangThai = status
                )
            )
        }
        cursor.close()

        if (ds.isEmpty()) {
            b.tvThongBaoRong.visibility = View.VISIBLE
        } else {
            b.tvThongBaoRong.visibility = View.GONE
            b.rvLichSuDoiQua.adapter = LichSuAdapter(ds) { item ->
                val intent = android.content.Intent(this, ManHinhChiTietVoucherActivity::class.java)
                intent.putExtra("TEN_VOUCHER", item.tieuDe)
                intent.putExtra("PHU_DE", item.phuDe)
                intent.putExtra("THOI_GIAN", item.thoiGian)
                startActivity(intent)
            }
        }
    }
}
