package com.example.apphotngsinhvin

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LocalDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "CampusQuestLocal.db"
        private const val DATABASE_VERSION = 6

        const val TABLE_USERS = "Users"
        const val TABLE_QUESTS = "Quests"
        const val TABLE_REWARDS = "Rewards"
        const val TABLE_REGISTRATIONS = "QuestRegistrations"
        const val TABLE_REWARD_HISTORY = "RewardHistory"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // 1. Tạo bảng Users
        val createUsers = """
            CREATE TABLE $TABLE_USERS (
                UserID INTEGER PRIMARY KEY AUTOINCREMENT,
                Username TEXT UNIQUE,
                Password TEXT DEFAULT '123456',
                FullName TEXT,
                Email TEXT,
                Faculty TEXT,
                Class TEXT,
                TotalXP INTEGER DEFAULT 0,
                TrainingPoints INTEGER DEFAULT 0,
                Level INTEGER DEFAULT 1
            )
        """.trimIndent()

        // 2. Tạo bảng Quests
        val createQuests = """
            CREATE TABLE $TABLE_QUESTS (
                QuestID INTEGER PRIMARY KEY AUTOINCREMENT,
                QuestCode TEXT UNIQUE,
                Title TEXT,
                Description TEXT,
                Category TEXT,
                Organizer TEXT,
                RewardXP INTEGER DEFAULT 0,
                RewardTrainingPoints INTEGER DEFAULT 0,
                StartTime TEXT,
                Location TEXT,
                Status TEXT DEFAULT 'DangMoDangKy'
            )
        """.trimIndent()

        // 3. Tạo bảng Rewards
        val createRewards = """
            CREATE TABLE $TABLE_REWARDS (
                RewardID INTEGER PRIMARY KEY AUTOINCREMENT,
                RewardName TEXT,
                Category TEXT,
                Description TEXT,
                XPCost INTEGER DEFAULT 0,
                StockQuantity INTEGER DEFAULT 0
            )
        """.trimIndent()

        // 4. Tạo bảng Lịch sử đăng ký / tham gia hoạt động
        val createRegistrations = """
            CREATE TABLE $TABLE_REGISTRATIONS (
                RegID INTEGER PRIMARY KEY AUTOINCREMENT,
                Username TEXT,
                QuestCode TEXT,
                QuestTitle TEXT,
                Organizer TEXT,
                RewardXP INTEGER DEFAULT 0,
                RewardDRL INTEGER DEFAULT 0,
                Status TEXT,
                RegisteredAt TEXT
            )
        """.trimIndent()

        // 5. Tạo bảng Lịch sử đổi quà
        val createRewardHistory = """
            CREATE TABLE $TABLE_REWARD_HISTORY (
                HistoryID INTEGER PRIMARY KEY AUTOINCREMENT,
                Username TEXT,
                RewardName TEXT,
                XPCost INTEGER DEFAULT 0,
                Status TEXT,
                RedeemedAt TEXT
            )
        """.trimIndent()

        db.execSQL(createUsers)
        db.execSQL(createQuests)
        db.execSQL(createRewards)
        db.execSQL(createRegistrations)
        db.execSQL(createRewardHistory)

        // Tự động chèn dữ liệu mẫu ban đầu
        chenDuLieuMau(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_QUESTS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_REWARDS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_REGISTRATIONS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_REWARD_HISTORY")
        onCreate(db)
    }

    private fun chenDuLieuMau(db: SQLiteDatabase) {
        // Dữ liệu Users mẫu
        val user1 = ContentValues().apply {
            put("Username", "2024CQ089")
            put("FullName", "Nguyễn Doãn Vinh Huy")
            put("Email", "huy.ndv@dtu.edu.vn")
            put("Faculty", "Khoa CNTT K24")
            put("Class", "2024CQ089")
            put("TotalXP", 1500)
            put("TrainingPoints", 85)
            put("Level", 5)
        }
        val user2 = ContentValues().apply {
            put("Username", "2024CQ012")
            put("FullName", "Trần Phương Uyên")
            put("Email", "uyen.tp@dtu.edu.vn")
            put("Faculty", "Khoa Ngôn Ngữ")
            put("Class", "2024CQ012")
            put("TotalXP", 1850)
            put("TrainingPoints", 88)
            put("Level", 5)
        }
        val user3 = ContentValues().apply {
            put("Username", "2021CQ001")
            put("FullName", "Lê Minh Triết")
            put("Email", "triet.lm@dtu.edu.vn")
            put("Faculty", "Khoa Kinh Tế")
            put("Class", "2021CQ001")
            put("TotalXP", 2300)
            put("TrainingPoints", 92)
            put("Level", 6)
        }
        val user4 = ContentValues().apply {
            put("Username", "2023CQ105")
            put("FullName", "Đỗ Hoàng Nam")
            put("Email", "nam.dh@dtu.edu.vn")
            put("Faculty", "Khoa KHMT")
            put("Class", "2023CQ105")
            put("TotalXP", 1620)
            put("TrainingPoints", 85)
            put("Level", 4)
        }
        db.insert(TABLE_USERS, null, user1)
        db.insert(TABLE_USERS, null, user2)
        db.insert(TABLE_USERS, null, user3)
        db.insert(TABLE_USERS, null, user4)

        // Dữ liệu Quests mẫu
        val quest1 = ContentValues().apply {
            put("QuestCode", "#QUEST-204")
            put("Title", "Workshop Android Cơ Bản & Di Động")
            put("Description", "Nhiệm vụ về thực hành lập trình ứng dụng Android bằng Kotlin. Nội dung gồm: tìm hiểu cấu trúc Activity, thiết kế giao diện XML, kết nối SQLite và thực hành mini-app trực tiếp cùng diễn giả CLB GDSC.")
            put("Category", "Học thuật & Kỹ năng")
            put("Organizer", "CLB GDSC • Khoa CNTT")
            put("RewardXP", 50)
            put("RewardTrainingPoints", 5)
            put("StartTime", "14:00 – Hôm nay")
            put("Location", "Hội trường C1")
            put("Status", "DangMoDangKy")
        }
        val quest2 = ContentValues().apply {
            put("QuestCode", "#QUEST-101")
            put("Title", "Hiến Máu Nhân Đạo Sắc Hồng")
            put("Description", "Nhiệm vụ tình nguyện vì cộng đồng. Nội dung gồm: đăng ký thông tin sức khỏe, khám sàng lọc miễn phí tại sảnh Nhà A, tham gia hiến máu nhân đạo và nhận giấy chứng nhận + điểm rèn luyện.")
            put("Category", "Tình nguyện")
            put("Organizer", "Đoàn Thanh Niên • Hội Sinh Viên")
            put("RewardXP", 100)
            put("RewardTrainingPoints", 10)
            put("StartTime", "07:30 – Thứ 6")
            put("Location", "Sảnh Nhà A")
            put("Status", "DangMoDangKy")
        }
        val quest3 = ContentValues().apply {
            put("QuestCode", "#QUEST-103")
            put("Title", "Đọc Sách Tại Thư Viện")
            put("Description", "Nhiệm vụ rèn luyện thói quen tự học và nghiên cứu. Nội dung gồm: check-in tại quầy thư viện trung tâm, đọc tối thiểu 60 phút tài liệu chuyên ngành hoặc kỹ năng mềm và chụp ảnh minh chứng.")
            put("Category", "Thói quen")
            put("Organizer", "Trung Tâm Thông Tin Thư Viện")
            put("RewardXP", 30)
            put("RewardTrainingPoints", 3)
            put("StartTime", "08:00 – 17:00")
            put("Location", "Thư viện TT")
            put("Status", "DangMoDangKy")
        }
        val quest4 = ContentValues().apply {
            put("QuestCode", "#QUEST-305")
            put("Title", "Giải Chạy Bộ Sinh Viên Khỏe")
            put("Description", "Nhiệm vụ rèn luyện thể thao nâng cao sức khỏe. Nội dung gồm: nhận số báo danh tại sân vận động trường, hoàn thành cự ly 3km và chụp ảnh check-in tại vạch đích.")
            put("Category", "Thể thao")
            put("Organizer", "Hội Sinh Viên • CLB Thể Thao")
            put("RewardXP", 80)
            put("RewardTrainingPoints", 8)
            put("StartTime", "06:30 – Chủ nhật")
            put("Location", "Sân vận động trường")
            put("Status", "DangMoDangKy")
        }
        val quest5 = ContentValues().apply {
            put("QuestCode", "#QUEST-402")
            put("Title", "Ngày Hội Việc Làm IT 2026")
            put("Description", "Nhiệm vụ định hướng nghề nghiệp công nghệ thông tin. Nội dung gồm: tham quan gian hàng doanh nghiệp, nộp CV thực tập và tham gia tọa đàm kỹ năng phỏng vấn.")
            put("Category", "Học thuật & Kỹ năng")
            put("Organizer", "Khoa CNTT • Doanh nghiệp")
            put("RewardXP", 60)
            put("RewardTrainingPoints", 6)
            put("StartTime", "08:30 – Thứ 7")
            put("Location", "Hội trường A1")
            put("Status", "DangMoDangKy")
        }
        db.insert(TABLE_QUESTS, null, quest1)
        db.insert(TABLE_QUESTS, null, quest2)
        db.insert(TABLE_QUESTS, null, quest3)
        db.insert(TABLE_QUESTS, null, quest4)
        db.insert(TABLE_QUESTS, null, quest5)

        // Dữ liệu Rewards mẫu
        val reward1 = ContentValues().apply {
            put("RewardName", "Áo Polo Campus Quest")
            put("Category", "Merch")
            put("Description", "Vải cotton cao cấp, Màu Navy • Phiên bản kỷ niệm")
            put("XPCost", 1200)
            put("StockQuantity", 5)
        }
        val reward2 = ContentValues().apply {
            put("RewardName", "Bình Giữ Nhiệt")
            put("Category", "Quà Campus")
            put("Description", "Inox 304 giữ nhiệt 12h, Khắc tên")
            put("XPCost", 800)
            put("StockQuantity", 10)
        }
        val reward3 = ContentValues().apply {
            put("RewardName", "Highlands 30K")
            put("Category", "E-Voucher")
            put("Description", "Áp dụng toàn quốc")
            put("XPCost", 200)
            put("StockQuantity", 50)
        }
        val reward4 = ContentValues().apply {
            put("RewardName", "Vé Phim CGV 3D")
            put("Category", "Vé 3D")
            put("Description", "Tất cả các rạp toàn quốc")
            put("XPCost", 350)
            put("StockQuantity", 20)
        }
        val reward5 = ContentValues().apply {
            put("RewardName", "Voucher KFC 50K")
            put("Category", "E-Voucher")
            put("Description", "Áp dụng tại tất cả cửa hàng KFC")
            put("XPCost", 300)
            put("StockQuantity", 30)
        }
        val reward6 = ContentValues().apply {
            put("RewardName", "Balo Campus Quest")
            put("Category", "Quà Campus")
            put("Description", "Balo chống nước, ngăn laptop 15.6 inch")
            put("XPCost", 1500)
            put("StockQuantity", 8)
        }
        db.insert(TABLE_REWARDS, null, reward1)
        db.insert(TABLE_REWARDS, null, reward2)
        db.insert(TABLE_REWARDS, null, reward3)
        db.insert(TABLE_REWARDS, null, reward4)
        db.insert(TABLE_REWARDS, null, reward5)
        db.insert(TABLE_REWARDS, null, reward6)

        // Dữ liệu mẫu Lịch sử hoạt động
        val reg1 = ContentValues().apply {
            put("Username", "2024CQ089")
            put("QuestCode", "#QUEST-101")
            put("QuestTitle", "Hiến Máu Nhân Đạo Sắc Hồng")
            put("Organizer", "Đoàn Thanh Niên • Hội Sinh Viên")
            put("RewardXP", 100)
            put("RewardDRL", 10)
            put("Status", "Đã tham gia")
            put("RegisteredAt", "20/11/2026 08:15")
        }
        val reg2 = ContentValues().apply {
            put("Username", "2024CQ089")
            put("QuestCode", "#QUEST-103")
            put("QuestTitle", "Đọc Sách Tại Thư Viện")
            put("Organizer", "Trung Tâm Thông Tin Thư Viện")
            put("RewardXP", 30)
            put("RewardDRL", 3)
            put("Status", "Đã đăng ký")
            put("RegisteredAt", "28/11/2026 09:30")
        }
        db.insert(TABLE_REGISTRATIONS, null, reg1)
        db.insert(TABLE_REGISTRATIONS, null, reg2)

        // Dữ liệu mẫu Lịch sử đổi quà
        val hist1 = ContentValues().apply {
            put("Username", "2024CQ089")
            put("RewardName", "Highlands 30K")
            put("XPCost", 200)
            put("Status", "Đã nhận quà")
            put("RedeemedAt", "15/11/2026 14:20")
        }
        val hist2 = ContentValues().apply {
            put("Username", "2024CQ089")
            put("RewardName", "Bình Giữ Nhiệt")
            put("XPCost", 800)
            put("Status", "Chờ nhận")
            put("RedeemedAt", "27/11/2026 16:05")
        }
        db.insert(TABLE_REWARD_HISTORY, null, hist1)
        db.insert(TABLE_REWARD_HISTORY, null, hist2)
    }

    fun kiemTraDangNhap(username: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT UserID FROM $TABLE_USERS WHERE Username = ? AND Password = ?",
            arrayOf(username, password)
        )
        val ok = cursor.moveToFirst()
        cursor.close()
        return ok
    }

    fun dangKyTaiKhoan(username: String, password: String, fullName: String, faculty: String, className: String): Boolean {
        val db = writableDatabase
        val check = db.rawQuery("SELECT UserID FROM $TABLE_USERS WHERE Username = ?", arrayOf(username))
        val exists = check.moveToFirst()
        check.close()
        if (exists) return false

        val values = ContentValues().apply {
            put("Username", username)
            put("Password", password)
            put("FullName", fullName)
            put("Email", "$username@dtu.edu.vn")
            put("Faculty", faculty)
            put("Class", className)
            put("TotalXP", 1500)
            put("TrainingPoints", 70)
            put("Level", 1)
        }
        return db.insert(TABLE_USERS, null, values) != -1L
    }

    fun daDangKyHoatDong(username: String, questCode: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT RegID FROM $TABLE_REGISTRATIONS WHERE Username = ? AND QuestCode = ?",
            arrayOf(username, questCode)
        )
        val exists = cursor.moveToFirst()
        cursor.close()
        return exists
    }

    fun dangKyHoatDong(
        username: String,
        questCode: String,
        title: String,
        organizer: String,
        xp: Int,
        drl: Int,
        status: String = "Đã đăng ký"
    ): Boolean {
        val db = writableDatabase
        if (daDangKyHoatDong(username, questCode)) {
            if (status == "Đã tham gia") {
                val cv = ContentValues().apply { put("Status", "Đã tham gia") }
                db.update(TABLE_REGISTRATIONS, cv, "Username = ? AND QuestCode = ?", arrayOf(username, questCode))
            }
            return false
        }
        val nowStr = java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.getDefault()).format(java.util.Date())
        val values = ContentValues().apply {
            put("Username", username)
            put("QuestCode", questCode)
            put("QuestTitle", title)
            put("Organizer", organizer)
            put("RewardXP", xp)
            put("RewardDRL", drl)
            put("Status", status)
            put("RegisteredAt", nowStr)
        }
        return db.insert(TABLE_REGISTRATIONS, null, values) != -1L
    }

    fun daThamGiaHoatDong(username: String, questCode: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT RegID FROM $TABLE_REGISTRATIONS WHERE Username = ? AND QuestCode = ? AND Status = 'Đã tham gia'",
            arrayOf(username, questCode)
        )
        val exists = cursor.moveToFirst()
        cursor.close()
        return exists
    }

    fun luuLichSuDoiQua(username: String, rewardName: String, xpCost: Int, status: String = "Chờ nhận"): Boolean {
        val db = writableDatabase
        val nowStr = java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.getDefault()).format(java.util.Date())
        val values = ContentValues().apply {
            put("Username", username)
            put("RewardName", rewardName)
            put("XPCost", xpCost)
            put("Status", status)
            put("RedeemedAt", nowStr)
        }
        return db.insert(TABLE_REWARD_HISTORY, null, values) != -1L
    }
}
