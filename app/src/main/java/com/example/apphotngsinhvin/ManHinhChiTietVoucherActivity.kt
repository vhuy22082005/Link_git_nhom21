package com.example.apphotngsinhvin

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.apphotngsinhvin.databinding.ManHinhChiTietVoucherBinding

class ManHinhChiTietVoucherActivity : AppCompatActivity() {

    private lateinit var b: ManHinhChiTietVoucherBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ManHinhChiTietVoucherBinding.inflate(layoutInflater)
        setContentView(b.root)

        val ten = intent.getStringExtra("TEN_VOUCHER") ?: "E-Voucher"
        val phuDe = intent.getStringExtra("PHU_DE") ?: ""
        val thoiGian = intent.getStringExtra("THOI_GIAN") ?: ""

        b.tvTenVoucher.text = ten
        b.tvThongTinDoi.text = phuDe
        b.tvThoiGianDoi.text = thoiGian
        b.tvMoTaVoucher.text = when {
            ten.contains("Highlands", true) -> "Áp dụng cho tất cả đồ uống tại hệ thống Highlands Coffee trên toàn quốc."
            ten.contains("KFC", true) -> "Áp dụng giảm trực tiếp 50.000đ cho hóa đơn tại tất cả cửa hàng KFC."
            ten.contains("CGV", true) -> "Đổi 01 vé xem phim 3D tại tất cả các rạp CGV trên toàn quốc."
            else -> "E-Voucher ưu đãi dành riêng cho sinh viên CampusQuest."
        }

        b.tvMaQrVoucher.text = "#VC-${ten.take(3).uppercase()}-${System.currentTimeMillis().toString().takeLast(4)}"

        b.btnQuayLai.setOnClickListener { finish() }

        b.btnSuDungVoucher.setOnClickListener {
            b.cardQrVoucher.visibility = View.VISIBLE
            b.btnSuDungVoucher.text = "Đã hiển thị mã QR"
            b.btnSuDungVoucher.isEnabled = false
        }
    }
}
