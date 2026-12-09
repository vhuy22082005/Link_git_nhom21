package com.example.apphotngsinhvin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemSuKienBinding

data class SuKien(
    val id: Long,
    val title: String,
    val category: String,
    val statusBadge: String,
    val rewardText: String,
    val time: String,
    val location: String,
    val btnText: String,
    val isPrimaryBtn: Boolean = false,
    val btnIconRes: Int = R.drawable.ic_qr_scan
)

class SuKienAdapter(
    private val dsSuKien: List<SuKien>,
    private val onItemClick: (SuKien) -> Unit,
    private val onBtnClick: (SuKien) -> Unit
) : RecyclerView.Adapter<SuKienAdapter.VH>() {

    class VH(val b: ItemSuKienBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemSuKienBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsSuKien.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsSuKien[position]
        val b = holder.b

        b.tvTitle.text = item.title
        b.tvCategory.text = item.category.uppercase()
        b.tvReward.text = item.rewardText
        b.tvTime.text = item.time
        b.tvLocation.text = item.location
        b.tvBtnText.text = "Tham gia ngay"
        b.ivBtnIcon.setImageResource(item.btnIconRes)

        if (item.statusBadge.isNotEmpty()) {
            b.tvStatusBadge.visibility = View.VISIBLE
            b.tvStatusBadge.text = item.statusBadge
            if (item.statusBadge.contains("Đã đăng ký")) {
                b.tvStatusBadge.setBackgroundColor(Color.parseColor("#FEF3C7"))
                b.tvStatusBadge.setTextColor(Color.parseColor("#B45309"))
            } else {
                b.tvStatusBadge.setBackgroundColor(Color.parseColor("#FEE2E2"))
                b.tvStatusBadge.setTextColor(Color.parseColor("#DC2626"))
            }
        } else {
            b.tvStatusBadge.visibility = View.GONE
        }

        if (item.isPrimaryBtn) {
            b.layoutActionBtn.setBackgroundColor(Color.parseColor("#1A56DB"))
            b.tvBtnText.setTextColor(Color.WHITE)
            b.ivBtnIcon.setColorFilter(Color.WHITE)
        } else {
            b.layoutActionBtn.setBackgroundColor(Color.parseColor("#EBF2FE"))
            b.tvBtnText.setTextColor(Color.parseColor("#1A56DB"))
            b.ivBtnIcon.setColorFilter(Color.parseColor("#1A56DB"))
        }

        holder.itemView.setOnClickListener { onItemClick(item) }
        b.layoutActionBtn.setOnClickListener { onBtnClick(item) }
    }
}
