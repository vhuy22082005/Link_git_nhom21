package com.example.apphotngsinhvin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphotngsinhvin.databinding.ManHinhXacNhanDoiQuaBinding

class ManHinhXacNhanDoiQuaActivity : AppCompatActivity() {

    private lateinit var b: ManHinhXacNhanDoiQuaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        b = ManHinhXacNhanDoiQuaBinding.inflate(layoutInflater)
        setContentView(b.root)

        ViewCompat.setOnApplyWindowInsetsListener(b.manHinhXacNhan) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        val tenQua = intent.getStringExtra("TEN_QUA") ?: "Áo Polo Campus Quest"
        b.tvTenQua.text = tenQua

        if (tenQua.contains("Bình", true)) {
            b.imgHinhQua.setImageResource(R.drawable.img_binh_giu_nhiet)
            b.tvXpCanDoi.text = "-800 XP"
            b.tvXpConLai.text = "Còn lại: 650 XP"
        }

        b.btnQuayLai.setOnClickListener {
            finish()
        }

        // Xử lý chỉnh sửa số điện thoại nhận SMS
        b.btnSuaSdt.setOnClickListener {
            val builder = androidx.appcompat.app.AlertDialog.Builder(this)
            builder.setTitle("Thay đổi số điện thoại nhận SMS")
            val input = android.widget.EditText(this).apply {
                inputType = android.text.InputType.TYPE_CLASS_PHONE
                setText(b.etSoDienThoai.text.toString().trim())
                setSelection(text.length)
                setPadding(48, 36, 48, 36)
            }
            builder.setView(input)
            builder.setPositiveButton("Lưu", null)
            builder.setNegativeButton("Hủy", null)
            val dialog = builder.create()
            dialog.show()

            dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val sdtMoi = input.text.toString().trim()
                val clean = sdtMoi.replace("\\s+".toRegex(), "").replace("-", "").replace(".", "")
                if (clean.length != 10 || !clean.all { it.isDigit() } || !clean.startsWith("0")) {
                    Toast.makeText(this, "Số điện thoại không hợp lệ! Vui lòng nhập đúng 10 số bắt đầu bằng số 0.", Toast.LENGTH_SHORT).show()
                    input.requestFocus()
                } else {
                    b.etSoDienThoai.setText(sdtMoi)
                    Toast.makeText(this, "Đã cập nhật số điện thoại: $sdtMoi", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }
            }
        }

        khoiTaoDanhSachPhuongThuc()
        khoiTaoDanhSachKichCo()

        // Bấm xác nhận chuyển sang màn hình thành công nhận mã QR
        b.btnXacNhanDoiQua.setOnClickListener {
            val sdt = b.etSoDienThoai.text.toString().trim()
            val clean = sdt.replace("\\s+".toRegex(), "").replace("-", "").replace(".", "")
            if (clean.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại nhận mã SMS!", Toast.LENGTH_SHORT).show()
                b.etSoDienThoai.requestFocus()
                return@setOnClickListener
            }

            if (clean.length != 10 || !clean.all { it.isDigit() } || !clean.startsWith("0")) {
                Toast.makeText(this, "Số điện thoại phải có đúng 10 chữ số (bắt đầu bằng số 0)!", Toast.LENGTH_SHORT).show()
                b.etSoDienThoai.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(this, "Mã SMS sẽ được gửi về SĐT: $sdt", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ManHinhDoiQuaThanhCongActivity::class.java)
            intent.putExtra("TEN_QUA", tenQua)
            intent.putExtra("SO_DIEN_THOAI", sdt)
            startActivity(intent)
        }
    }

    private fun khoiTaoDanhSachPhuongThuc() {
        val dsPhuongThuc = listOf(
            PhuongThucNhan(1, "Tại Campus", "Văn phòng Đoàn - A1", R.drawable.ic_nav_events, daChon = true),
            PhuongThucNhan(2, "Ký túc xá", "Sảnh KTX Khu A / B", R.drawable.ic_nav_events, daChon = false),
            PhuongThucNhan(3, "Khoa CNTT", "Phòng A102 - Tòa A1", R.drawable.ic_nav_events, daChon = false)
        )

        b.rvPhuongThucNhan.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        b.rvPhuongThucNhan.adapter = PhuongThucNhanAdapter(dsPhuongThuc) { pt ->
            Toast.makeText(this, "Phương thức: ${pt.ten}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun khoiTaoDanhSachKichCo() {
        val dsSize = listOf(
            KichCo("S", daChon = false),
            KichCo("M", daChon = false),
            KichCo("L", daChon = true),
            KichCo("XL", daChon = false),
            KichCo("XXL", daChon = false)
        )

        b.rvKichCo.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        b.rvKichCo.adapter = KichCoAdapter(dsSize) { sz ->
            Toast.makeText(this, "Đã chọn kích cỡ: ${sz.size}", Toast.LENGTH_SHORT).show()
        }
    }
}
