package com.example.apphotngsinhvin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemPhuongThucNhanBinding

data class PhuongThucNhan(
    val id: Int,
    val ten: String,
    val moTa: String,
    val iconRes: Int,
    var daChon: Boolean = false
)

class PhuongThucNhanAdapter(
    private val dsPhuongThuc: List<PhuongThucNhan>,
    private val onChon: (PhuongThucNhan) -> Unit
) : RecyclerView.Adapter<PhuongThucNhanAdapter.VH>() {

    class VH(val b: ItemPhuongThucNhanBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemPhuongThucNhanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsPhuongThuc.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsPhuongThuc[position]
        val b = holder.b
        val context = b.root.context

        b.tvTenPhuongThuc.text = item.ten
        b.tvMoTaPhuongThuc.text = item.moTa
        b.ivIconPhuongThuc.setImageResource(item.iconRes)

        if (item.daChon) {
            b.layoutPhuongThuc.setBackgroundColor(Color.parseColor("#EBF2FE"))
            b.ivIconPhuongThuc.setColorFilter(ContextCompat.getColor(context, R.color.primary))
            b.ivCheckPhuongThuc.setImageResource(R.drawable.ic_check_circle_green)
            b.ivCheckPhuongThuc.setColorFilter(ContextCompat.getColor(context, R.color.primary))
        } else {
            b.layoutPhuongThuc.setBackgroundColor(Color.parseColor("#F1F5F9"))
            b.ivIconPhuongThuc.setColorFilter(ContextCompat.getColor(context, R.color.tag_text_gray))
            b.ivCheckPhuongThuc.setImageResource(R.drawable.ic_radio_uncheck)
            b.ivCheckPhuongThuc.clearColorFilter()
        }

        holder.itemView.setOnClickListener {
            val viTriTruoc = dsPhuongThuc.indexOfFirst { it.daChon }
            if (viTriTruoc != position) {
                if (viTriTruoc != -1) dsPhuongThuc[viTriTruoc].daChon = false
                item.daChon = true
                notifyItemChanged(viTriTruoc)
                notifyItemChanged(position)
                onChon(item)
            }
        }
    }
}
