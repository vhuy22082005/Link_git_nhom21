package com.example.apphotngsinhvin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemLichSuBinding

data class MucLichSu(
    val tieuDe: String,
    val phuDe: String,
    val thoiGian: String,
    val trangThai: String
)

class LichSuAdapter(
    private val dsLichSu: List<MucLichSu>,
    private val onDetailClick: ((MucLichSu) -> Unit)? = null
) : RecyclerView.Adapter<LichSuAdapter.VH>() {

    class VH(val b: ItemLichSuBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemLichSuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsLichSu.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = dsLichSu[position]
        val b = holder.b

        b.tvTieuDe.text = item.tieuDe
        b.tvPhuDe.text = item.phuDe
        b.tvThoiGian.text = item.thoiGian
        b.tvTrangThai.text = item.trangThai

        when (item.trangThai) {
            "Đã tham gia", "Đã nhận quà", "Hoàn thành" -> {
                b.tvTrangThai.setBackgroundColor(Color.parseColor("#DCFCE7"))
                b.tvTrangThai.setTextColor(Color.parseColor("#15803D"))
            }
            "Đã đăng ký" -> {
                b.tvTrangThai.setBackgroundColor(Color.parseColor("#DBEAFE"))
                b.tvTrangThai.setTextColor(Color.parseColor("#1D4ED8"))
            }
            else -> {
                b.tvTrangThai.setBackgroundColor(Color.parseColor("#FEF3C7"))
                b.tvTrangThai.setTextColor(Color.parseColor("#B45309"))
            }
        }

        val isVoucher = item.tieuDe.contains("Highlands", true) ||
            item.tieuDe.contains("KFC", true) ||
            item.tieuDe.contains("CGV", true) ||
            item.tieuDe.contains("Voucher", true)
        if (isVoucher && onDetailClick != null) {
            b.btnXemChiTiet.visibility = android.view.View.VISIBLE
            b.btnXemChiTiet.setOnClickListener { onDetailClick.invoke(item) }
        } else {
            b.btnXemChiTiet.visibility = android.view.View.GONE
        }
    }
}
