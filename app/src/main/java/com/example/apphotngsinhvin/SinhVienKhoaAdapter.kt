package com.example.apphotngsinhvin

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemSinhVienKhoaBinding

data class SinhVienKhoa(
    val id: Long,
    val rank: Int,
    val name: String,
    val username: String,
    val faculty: String,
    val className: String,
    val xp: Int,
    val drl: Int
)

class SinhVienKhoaAdapter(
    private val dsSinhVien: List<SinhVienKhoa>,
    private val onCongDiemClick: (SinhVienKhoa) -> Unit,
    private val onItemClick: (SinhVienKhoa) -> Unit
) : RecyclerView.Adapter<SinhVienKhoaAdapter.VH>() {

    class VH(val b: ItemSinhVienKhoaBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemSinhVienKhoaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = dsSinhVien.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val sv = dsSinhVien[position]
        val b = holder.b

        b.tvRankTag.text = "#${sv.rank}"
        b.tvStudentName.text = sv.name
        b.tvStudentClass.text = "${sv.username} • ${sv.className}"
        b.tvStudentXP.text = "${sv.xp} XP"
        b.tvStudentDRL.text = "${sv.drl} ĐRL"

        when (sv.name) {
            "Lê Minh Triết" -> b.ivAvatar.setImageResource(R.drawable.img_avatar_nam_sinh_vien_1)
            "Trần Phương Uyên" -> b.ivAvatar.setImageResource(R.drawable.img_avatar_nu_sinh_vien)
            "Đỗ Hoàng Nam" -> b.ivAvatar.setImageResource(R.drawable.img_avatar_nam_sinh_vien_2)
            else -> b.ivAvatar.setImageResource(R.drawable.img_user_avatar)
        }

        if (position % 2 == 0) {
            b.btnCongDiem.setBackgroundColor(Color.parseColor("#D97706"))
            b.btnCongDiem.setTextColor(Color.WHITE)
        } else {
            b.btnCongDiem.setBackgroundColor(Color.parseColor("#EBF2FE"))
            b.btnCongDiem.setTextColor(Color.parseColor("#1A56DB"))
        }

        b.btnCongDiem.setOnClickListener { onCongDiemClick(sv) }
        b.btnChiTiet.setOnClickListener { onItemClick(sv) }
        holder.itemView.setOnClickListener { onItemClick(sv) }
    }
}
