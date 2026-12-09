package com.example.apphotngsinhvin

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemNoiDungNhiemVuBinding

data class NoiDungNhiemVu(
    val tieuDe: String,
    val noiDung: String
)

class NoiDungNhiemVuAdapter(
    private val dsNoiDung: List<NoiDungNhiemVu>
) : RecyclerView.Adapter<NoiDungNhiemVuAdapter.VH>() {

    class VH(val b: ItemNoiDungNhiemVuBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemNoiDungNhiemVuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsNoiDung.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsNoiDung[position]
        holder.b.tvTieuDeMuc.text = item.tieuDe
        holder.b.tvNoiDungMuc.text = item.noiDung
    }
}
