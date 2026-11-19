package com.example.apphotngsinhvin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemQuestKhoaBinding

data class QuestKhoa(
    val maQuest: String,
    val tieuDe: String,
    val donVi: String,
    val trangThai: String,
    val bgTrangThaiRes: Int,
    val mauTextTrangThai: Int,
    val iconRes: Int,
    val bgIconRes: Int,
    val xp: Int,
    val drl: Int,
    val tagPhuText: String? = null,
    val tagPhuIconRes: Int = 0,
    val bgTagPhuRes: Int = 0,
    val tienDoText: String,
    val tienDoPhanTram: String,
    val progress: Int
)

class QuestKhoaAdapter(
    private val dsQuest: List<QuestKhoa>,
    private val onItemClick: ((QuestKhoa) -> Unit)? = null
) : RecyclerView.Adapter<QuestKhoaAdapter.VH>() {

    class VH(val b: ItemQuestKhoaBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemQuestKhoaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsQuest.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val q = dsQuest[position]
        val b = holder.b

        b.tvMaQuest.text = q.maQuest
        b.tvTieuDe.text = q.tieuDe
        b.tvDonVi.text = q.donVi
        b.tvTrangThai.text = q.trangThai
        b.tvTrangThai.setBackgroundResource(q.bgTrangThaiRes)
        b.tvTrangThai.setTextColor(q.mauTextTrangThai)
        b.ivQuestIcon.setImageResource(q.iconRes)
        b.flQuestIcon.setBackgroundResource(q.bgIconRes)
        b.tvXp.text = "+${q.xp} XP"
        b.tvDrl.text = "+${q.drl} ĐRL"

        if (q.tagPhuText != null) {
            b.boxTagPhu.visibility = View.VISIBLE
            b.tvTagPhu.text = q.tagPhuText
            b.ivTagPhu.setImageResource(q.tagPhuIconRes)
            b.boxTagPhu.setBackgroundResource(q.bgTagPhuRes)
        } else {
            b.boxTagPhu.visibility = View.GONE
        }

        b.tvTienDoText.text = q.tienDoText
        b.tvTienDoPhanTram.text = q.tienDoPhanTram
        b.pbTienDo.progress = q.progress

        holder.itemView.setOnClickListener { onItemClick?.invoke(q) }
    }
}
