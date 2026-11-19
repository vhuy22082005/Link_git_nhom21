package com.example.apphotngsinhvin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphotngsinhvin.databinding.ItemMinhChungBinding

enum class KieuMinhChung { QR_QUIZ, ANH_GPS, BTC_DONG_GOP }

data class MinhChung(
    val id: String,
    val hoTen: String,
    val mssvLop: String,
    val gio: String,
    val avatarRes: Int,
    val kieu: KieuMinhChung,
    val xp: Int,
    val drl: Int,
    val huyHieu: String? = null,
    val gioCheckin: String = "",
    val diemQuiz: String = "",
    val viTriHangGhe: String = "",
    val gpsStatus: String = "",
    val thietBi: String = "",
    val hinhAnhRes: Int = 0,
    val tieuDeBtc: String = "",
    val moTaBtc: String = "",
    val heSoBtc: String = "",
    var daDuyet: Boolean = false
)

class MinhChungAdapter(
    val ds: MutableList<MinhChung>,
    private val onDuyet: (MinhChung, Int) -> Unit,
    private val onTuChoi: (MinhChung, Int) -> Unit
) : RecyclerView.Adapter<MinhChungAdapter.VH>() {

    class VH(val b: ItemMinhChungBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemMinhChungBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = ds.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = ds[position]
        val b = holder.b

        b.tvHoTen.text = item.hoTen
        b.tvMssvLop.text = item.mssvLop
        b.tvGio.text = item.gio
        b.ivAvatar.setImageResource(item.avatarRes)
        b.tvXp.text = "+${item.xp} XP"
        b.tvDrl.text = "+${item.drl} ĐRL"

        // Huy hiệu phụ
        if (item.huyHieu != null) {
            b.boxHuyHieu.visibility = View.VISIBLE
            b.tvHuyHieu.text = item.huyHieu
        } else {
            b.boxHuyHieu.visibility = View.GONE
        }

        // Ẩn tất cả các khối trước khi hiển thị theo loại
        b.boxChiTietQrQuiz.visibility = View.GONE
        b.boxChiTietGpsAnh.visibility = View.GONE
        b.boxChiTietBtc.visibility = View.GONE
        b.tvBadgeHeSoBtc.visibility = View.GONE

        when (item.kieu) {
            KieuMinhChung.QR_QUIZ -> {
                b.boxChiTietQrQuiz.visibility = View.VISIBLE
                b.tvGioCheckinQr.text = item.gioCheckin
                b.tvDiemQuiz.text = item.diemQuiz
                b.tvLabelPhanThuong.text = "PHẦN THƯỞNG ĐỀ XUẤT CẤP:"
            }
            KieuMinhChung.ANH_GPS -> {
                b.boxChiTietGpsAnh.visibility = View.VISIBLE
                b.tvViTriHangGhe.text = item.viTriHangGhe
                b.tvGpsStatus.text = item.gpsStatus
                b.tvThietBi.text = item.thietBi
                if (item.hinhAnhRes != 0) b.ivHinhAnhCheckin.setImageResource(item.hinhAnhRes)
                b.tvLabelPhanThuong.text = "PHẦN THƯỞNG ĐỀ XUẤT:"
            }
            KieuMinhChung.BTC_DONG_GOP -> {
                b.boxChiTietBtc.visibility = View.VISIBLE
                b.tvTieuDeBtc.text = item.tieuDeBtc
                b.tvMoTaBtc.text = item.moTaBtc
                b.tvLabelPhanThuong.text = "THƯỞNG CỐNG HIẾN BTC (ĐẶC BIỆT):"
                if (item.heSoBtc.isNotEmpty()) {
                    b.tvBadgeHeSoBtc.visibility = View.VISIBLE
                    b.tvBadgeHeSoBtc.text = item.heSoBtc
                }
            }
        }

        // Xử lý trạng thái duyệt
        if (item.daDuyet) {
            b.rowNutHanhDong.visibility = View.GONE
            b.rowDaDuyet.visibility = View.VISIBLE
        } else {
            b.rowNutHanhDong.visibility = View.VISIBLE
            b.rowDaDuyet.visibility = View.GONE
        }

        b.btnDuyet.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) onDuyet(item, pos)
        }

        b.btnTuChoi.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) onTuChoi(item, pos)
        }
    }
}
