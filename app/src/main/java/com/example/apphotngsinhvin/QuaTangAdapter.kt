package com.example.apphotngsinhvin

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemQuaTangBinding

data class QuaTang(
    val id: Long,
    val tenQua: String,
    val moTa: String,
    val xpCost: Int,
    val stock: Int,
    val category: String,
    val hinhAnhRes: Int = R.drawable.img_ao_polo
)

class QuaTangAdapter(
    private val dsQua: List<QuaTang>,
    private val onItemClick: (QuaTang) -> Unit,
    private val onDoiClick: (QuaTang) -> Unit
) : RecyclerView.Adapter<QuaTangAdapter.VH>() {

    class VH(val b: ItemQuaTangBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemQuaTangBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsQua.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsQua[position]
        val b = holder.b

        b.tvTenQua.text = item.tenQua
        b.tvMoTa.text = item.moTa
        b.tvGiaXp.text = "${item.xpCost} XP"
        b.tvStock.text = "Còn ${item.stock} món"
        b.ivHinhAnh.setImageResource(item.hinhAnhRes)

        holder.itemView.setOnClickListener { onItemClick(item) }
        b.btnDoiNgay.setOnClickListener { onDoiClick(item) }
    }
}
