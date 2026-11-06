package com.example.apphotngsinhvin

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemAnhMinhChungBinding

data class AnhMinhChung(
    val id: Int,
    val imageRes: Int,
    val ghiChu: String
)

class AnhMinhChungAdapter(
    private val dsAnh: MutableList<AnhMinhChung>,
    private val onXoaAnh: (Int) -> Unit
) : RecyclerView.Adapter<AnhMinhChungAdapter.VH>() {

    class VH(val b: ItemAnhMinhChungBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemAnhMinhChungBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsAnh.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsAnh[position]
        holder.b.ivHinhAnh.setImageResource(item.imageRes)
        holder.b.tvGhiChuAnh.text = item.ghiChu

        holder.b.btnXoaAnh.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                onXoaAnh(currentPos)
            }
        }
    }
}
