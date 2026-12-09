package com.example.apphotngsinhvin

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemNhiemVuSinhVienBinding

data class NhiemVuSinhVien(
    val id: Long,
    val maQuest: String,
    val tenNhiemVu: String,
    val organizer: String,
    val rewardXP: Int,
    val rewardDRL: Int,
    val startTime: String,
    val location: String,
    val category: String,
    val status: String
)

class NhiemVuSinhVienAdapter(
    private val dsNhiemVu: List<NhiemVuSinhVien>,
    private val onItemClick: (NhiemVuSinhVien) -> Unit,
    private val onActionClick: (NhiemVuSinhVien) -> Unit
) : RecyclerView.Adapter<NhiemVuSinhVienAdapter.VH>() {

    class VH(val b: ItemNhiemVuSinhVienBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemNhiemVuSinhVienBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsNhiemVu.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val q = dsNhiemVu[position]
        val b = holder.b

        b.tvTenNhiemVu.text = q.tenNhiemVu
        b.tvOrganizer.text = q.organizer
        b.tvRewardXP.text = "+${q.rewardXP} XP"
        b.tvRewardDRL.text = "+${q.rewardDRL} ĐRL"
        b.tvTime.text = q.startTime
        b.tvLocation.text = q.location

        // Tùy chỉnh icon theo danh mục
        when {
            q.tenNhiemVu.contains("Android", true) -> {
                b.ivIcon.setImageResource(R.drawable.ic_code_brackets)
            }
            q.tenNhiemVu.contains("Hiến máu", true) -> {
                b.ivIcon.setImageResource(R.drawable.ic_hand_heart)
            }
            q.tenNhiemVu.contains("Chạy Bộ", true) -> {
                b.ivIcon.setImageResource(R.drawable.ic_running_shoe)
            }
            q.tenNhiemVu.contains("Việc Làm", true) -> {
                b.ivIcon.setImageResource(R.drawable.ic_laptop)
            }
            else -> {
                b.ivIcon.setImageResource(R.drawable.ic_book_open)
            }
        }
        b.tvNutAction.text = "Tham gia ngay"
        b.ivNutAction.setImageResource(R.drawable.ic_heart_filled)

        if (q.status == "Đã tham gia") {
            b.tvNutAction.text = "Đã tham gia"
            b.btnHanhDong.isEnabled = false
            b.btnHanhDong.alpha = 0.6f
            holder.itemView.setOnClickListener(null)
            b.btnHanhDong.setOnClickListener(null)
        } else {
            b.btnHanhDong.isEnabled = true
            b.btnHanhDong.alpha = 1.0f
            holder.itemView.setOnClickListener { onItemClick(q) }
            b.btnHanhDong.setOnClickListener { onActionClick(q) }
        }
    }
}
