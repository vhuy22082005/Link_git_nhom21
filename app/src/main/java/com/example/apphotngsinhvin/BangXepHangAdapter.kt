package com.example.apphotngsinhvin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemBangXepHangBinding

data class XepHangUser(
    val hang: Int,
    val ten: String,
    val khoa: String,
    val xp: Int,
    val avatarRes: Int = R.drawable.img_user_avatar
)

class BangXepHangAdapter(
    private val dsUser: List<XepHangUser>,
    private val onItemClick: ((XepHangUser) -> Unit)? = null
) : RecyclerView.Adapter<BangXepHangAdapter.VH>() {

    class VH(val b: ItemBangXepHangBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemBangXepHangBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsUser.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val u = dsUser[position]
        val b = holder.b

        b.tvRankNumber.text = "${u.hang}"
        b.tvUserName.text = u.ten
        b.tvUserFaculty.text = u.khoa
        b.ivAvatar.setImageResource(u.avatarRes)

        when (u.hang) {
            1 -> {
                b.itemContainer.setBackgroundColor(Color.parseColor("#FEF3C7"))
                b.tvRankNumber.setBackgroundColor(Color.parseColor("#D97706"))
                b.tvUserXP.setTextColor(Color.parseColor("#B45309"))
                b.tvUserXP.text = "${u.xp} XP 🥇"
            }
            2 -> {
                b.itemContainer.setBackgroundColor(Color.parseColor("#F1F5F9"))
                b.tvRankNumber.setBackgroundColor(Color.parseColor("#64748B"))
                b.tvUserXP.setTextColor(Color.parseColor("#475569"))
                b.tvUserXP.text = "${u.xp} XP 🥈"
            }
            3 -> {
                b.itemContainer.setBackgroundColor(Color.parseColor("#FFEDD5"))
                b.tvRankNumber.setBackgroundColor(Color.parseColor("#EA580C"))
                b.tvUserXP.setTextColor(Color.parseColor("#C2410C"))
                b.tvUserXP.text = "${u.xp} XP 🥉"
            }
            else -> {
                b.itemContainer.setBackgroundColor(Color.parseColor("#F8FAFC"))
                b.tvRankNumber.setBackgroundColor(Color.parseColor("#94A3B8"))
                b.tvUserXP.setTextColor(Color.parseColor("#64748B"))
                b.tvUserXP.text = "${u.xp} XP"
            }
        }

        holder.itemView.setOnClickListener { onItemClick?.invoke(u) }
    }
}
