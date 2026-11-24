package com.example.apphotngsinhvin

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemLoaiHoatDongBinding

data class LoaiHoatDong(
    val id: Int,
    val tenLoai: String,
    var daChon: Boolean = false
)

class LoaiHoatDongAdapter(
    private val dsLoai: List<LoaiHoatDong>,
    private val onChonLoai: (LoaiHoatDong) -> Unit
) : RecyclerView.Adapter<LoaiHoatDongAdapter.VH>() {

    class VH(val b: ItemLoaiHoatDongBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemLoaiHoatDongBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsLoai.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsLoai[position]
        val context = holder.itemView.context

        holder.b.tvTenLoai.text = item.tenLoai

        if (item.daChon) {
            holder.b.tvTenLoai.setBackgroundResource(R.drawable.bg_chip_loai_selected)
            holder.b.tvTenLoai.setTextColor(ContextCompat.getColor(context, R.color.white))
            holder.b.tvTenLoai.typeface = Typeface.DEFAULT_BOLD
        } else {
            holder.b.tvTenLoai.setBackgroundResource(R.drawable.bg_chip_loai_unselected)
            holder.b.tvTenLoai.setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            holder.b.tvTenLoai.typeface = Typeface.DEFAULT
        }

        holder.itemView.setOnClickListener {
            val viTriTruoc = dsLoai.indexOfFirst { it.daChon }
            if (viTriTruoc != position) {
                if (viTriTruoc != -1) dsLoai[viTriTruoc].daChon = false
                item.daChon = true
                notifyItemChanged(viTriTruoc)
                notifyItemChanged(position)
                onChonLoai(item)
            }
        }
    }
}

typealias TaoNhiemVuAdapter = LoaiHoatDongAdapter
