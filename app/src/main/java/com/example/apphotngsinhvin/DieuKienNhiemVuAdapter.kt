package com.example.apphotngsinhvin

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemDieuKienNhiemVuBinding

data class DieuKienNhiemVu(
    val buoc: Int,
    val tieuDe: String,
    val moTa: String,
    var daHoanThanh: Boolean = false
)

class DieuKienNhiemVuAdapter(
    private val dsDieuKien: List<DieuKienNhiemVu>,
    private val onItemClick: ((DieuKienNhiemVu) -> Unit)? = null
) : RecyclerView.Adapter<DieuKienNhiemVuAdapter.VH>() {

    class VH(val b: ItemDieuKienNhiemVuBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemDieuKienNhiemVuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsDieuKien.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsDieuKien[position]
        val b = holder.b
        val context = b.root.context

        b.tvBuoc.text = "${item.buoc}"
        b.tvTieuDeDieuKien.text = item.tieuDe
        b.tvMoTaDieuKien.text = item.moTa

        if (item.daHoanThanh) {
            b.ivTrangThaiDieuKien.setImageResource(R.drawable.ic_checkbox_checked)
            b.ivTrangThaiDieuKien.setColorFilter(ContextCompat.getColor(context, R.color.primary))
        } else {
            b.ivTrangThaiDieuKien.setImageResource(R.drawable.ic_radio_uncheck)
            b.ivTrangThaiDieuKien.clearColorFilter()
        }

        holder.itemView.setOnClickListener {
            item.daHoanThanh = !item.daHoanThanh
            notifyItemChanged(position)
            onItemClick?.invoke(item)
        }
    }
}
