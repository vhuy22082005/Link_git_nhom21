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
    private var selectedDiaDiem = "Tại Campus • Văn phòng Đoàn - A1"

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

        val dbHelper = LocalDatabaseHelper(this)
        val db = dbHelper.readableDatabase
        val username = SessionManager.getUser(this)
        var userXP = 1500
        val uCursor = db.rawQuery("SELECT TotalXP FROM ${LocalDatabaseHelper.TABLE_USERS} WHERE Username = ?", arrayOf(username))
        if (uCursor.moveToFirst()) {
            userXP = uCursor.getInt(0)
        }
        uCursor.close()

        val xpCost: Int
        when {
            tenQua.contains("Bình", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_binh_giu_nhiet)
                b.tvMoTaQua.text = "Inox 304 giữ nhiệt 12h, Khắc tên"
                xpCost = 800
            }
            tenQua.contains("Highlands", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_cafe_highlands)
                b.tvMoTaQua.text = "Voucher đồ uống • Áp dụng toàn quốc"
                xpCost = 200
            }
            tenQua.contains("KFC", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_kfc_chicken)
                b.tvMoTaQua.text = "Áp dụng tại tất cả cửa hàng KFC"
                xpCost = 300
            }
            tenQua.contains("Balo", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_balo_campus)
                b.tvMoTaQua.text = "Balo chống nước, ngăn laptop 15.6 inch"
                xpCost = 1500
            }
            tenQua.contains("CGV", true) -> {
                b.imgHinhQua.setImageResource(R.drawable.img_cgv_ticket)
                b.tvMoTaQua.text = "Vé 3D • Tất cả các rạp toàn quốc"
                xpCost = 350
            }
            else -> {
                b.imgHinhQua.setImageResource(R.drawable.img_ao_polo)
                b.tvMoTaQua.text = "Vải cotton cao cấp, Màu Navy • Phiên bản kỷ niệm"
                xpCost = 1200
            }
        }

        b.tvDiemHienTai.text = "$userXP XP"
        b.tvXpCanDoi.text = "-$xpCost XP"
        b.tvXpConLai.text = "Còn lại: ${userXP - xpCost} XP"

        // Chỉ hiện chọn kích cỡ cho Áo Polo
        val showSize = tenQua.contains("Áo", true)
        b.layoutKichCoHeader.visibility = if (showSize) android.view.View.VISIBLE else android.view.View.GONE
        b.rvKichCo.visibility = if (showSize) android.view.View.VISIBLE else android.view.View.GONE

        // Ẩn phương thức nhận cho E-Voucher (Highlands, KFC, CGV)
        val isVoucher = tenQua.contains("Highlands", true) || tenQua.contains("KFC", true) || tenQua.contains("CGV", true)
        b.layoutPhuongThucHeader.visibility = if (isVoucher) android.view.View.GONE else android.view.View.VISIBLE
        b.rvPhuongThucNhan.visibility = if (isVoucher) android.view.View.GONE else android.view.View.VISIBLE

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

            val wDb = dbHelper.writableDatabase
            wDb.execSQL("UPDATE ${LocalDatabaseHelper.TABLE_USERS} SET TotalXP = MAX(0, TotalXP - ?) WHERE Username = ?", arrayOf(xpCost, username))
            wDb.execSQL("UPDATE ${LocalDatabaseHelper.TABLE_REWARDS} SET StockQuantity = MAX(0, StockQuantity - 1) WHERE RewardName = ?", arrayOf(tenQua))
            dbHelper.luuLichSuDoiQua(username, tenQua, xpCost, "Chờ nhận")
            Toast.makeText(this, "Mã SMS sẽ được gửi về SĐT: $sdt", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ManHinhDoiQuaThanhCongActivity::class.java)
            intent.putExtra("TEN_QUA", tenQua)
            intent.putExtra("SO_DIEN_THOAI", sdt)
            intent.putExtra("XP_COST", xpCost)
            intent.putExtra("USER_XP_REMAINING", (userXP - xpCost).coerceAtLeast(0))
            intent.putExtra("DIA_DIEM_NHAN", selectedDiaDiem)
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
            selectedDiaDiem = "${pt.ten} • ${pt.moTa}"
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
