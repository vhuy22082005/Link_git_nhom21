package com.example.apphotngsinhvin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemTieuChiNhiemVuBinding

data class TieuChiNhiemVu(
    val id: Int,
    val tenTieuChi: String,
    val moTa: String,
    val batBuoc: Boolean,
    val iconRes: Int,
    var daChon: Boolean = true
)

class TieuChiNhiemVuAdapter(
    private val dsTieuChi: List<TieuChiNhiemVu>,
    private val onToggle: (TieuChiNhiemVu) -> Unit
) : RecyclerView.Adapter<TieuChiNhiemVuAdapter.VH>() {

    class VH(val b: ItemTieuChiNhiemVuBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemTieuChiNhiemVuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsTieuChi.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsTieuChi[position]
        val context = holder.itemView.context
        val b = holder.b

        b.tvTenTieuChi.text = item.tenTieuChi
        b.tvMoTaTieuChi.text = item.moTa
        b.ivIconTieuChi.setImageResource(item.iconRes)

        if (item.batBuoc) {
            b.tvBatBuoc.text = "Bắt buộc"
            b.tvBatBuoc.setBackgroundResource(R.drawable.bg_pill_dark_green)
            b.tvBatBuoc.setTextColor(Color.WHITE)
        } else {
            b.tvBatBuoc.text = "Tùy chọn"
            b.tvBatBuoc.setBackgroundResource(R.drawable.bg_pill_gray_light)
            b.tvBatBuoc.setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
        }

        capNhatTrangThaiCheckbox(b, item.daChon)

        holder.itemView.setOnClickListener {
            item.daChon = !item.daChon
            capNhatTrangThaiCheckbox(b, item.daChon)
            onToggle(item)
        }
    }

    private fun capNhatTrangThaiCheckbox(b: ItemTieuChiNhiemVuBinding, daChon: Boolean) {
        val context = b.root.context
        if (daChon) {
            b.ivToggleStatus.setImageResource(R.drawable.ic_checkbox_checked)
            b.ivToggleStatus.setColorFilter(ContextCompat.getColor(context, R.color.primary))
            b.root.alpha = 1.0f
        } else {
            b.ivToggleStatus.setImageResource(R.drawable.ic_radio_uncheck)
            b.ivToggleStatus.setColorFilter(ContextCompat.getColor(context, R.color.tag_text_gray))
            b.root.alpha = 0.55f
        }
    }
}
