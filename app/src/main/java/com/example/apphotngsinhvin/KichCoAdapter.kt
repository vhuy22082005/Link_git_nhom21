package com.example.apphotngsinhvin

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemKichCoBinding

data class KichCo(
    val size: String,
    var daChon: Boolean = false
)

class KichCoAdapter(
    private val dsKichCo: List<KichCo>,
    private val onChonSize: (KichCo) -> Unit
) : RecyclerView.Adapter<KichCoAdapter.VH>() {

    class VH(val b: ItemKichCoBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemKichCoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsKichCo.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsKichCo[position]
        val context = holder.itemView.context

        holder.b.tvSize.text = if (item.daChon) "${item.size} (Đã chọn)" else item.size

        if (item.daChon) {
            holder.b.tvSize.setBackgroundResource(R.drawable.bg_chip_loai_selected)
            holder.b.tvSize.setTextColor(ContextCompat.getColor(context, R.color.white))
            holder.b.tvSize.typeface = Typeface.DEFAULT_BOLD
        } else {
            holder.b.tvSize.setBackgroundResource(R.drawable.bg_chip_loai_unselected)
            holder.b.tvSize.setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            holder.b.tvSize.typeface = Typeface.DEFAULT_BOLD
        }

        holder.itemView.setOnClickListener {
            val viTriTruoc = dsKichCo.indexOfFirst { it.daChon }
            if (viTriTruoc != position) {
                if (viTriTruoc != -1) dsKichCo[viTriTruoc].daChon = false
                item.daChon = true
                notifyItemChanged(viTriTruoc)
                notifyItemChanged(position)
                onChonSize(item)
            }
        }
    }
}
