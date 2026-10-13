package com.example.apphotngsinhvin

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LocalDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "CampusQuestLocal.db"
        private const val DATABASE_VERSION = 2

        const val TABLE_USERS = "Users"
        const val TABLE_QUESTS = "Quests"
        const val TABLE_REWARDS = "Rewards"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // 1. Tạo bảng Users
        val createUsers = """
            CREATE TABLE $TABLE_USERS (
                UserID INTEGER PRIMARY KEY AUTOINCREMENT,
                Username TEXT UNIQUE,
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

        db.execSQL(createUsers)
        db.execSQL(createQuests)
        db.execSQL(createRewards)

        // Tự động chèn dữ liệu mẫu ban đầu
        chenDuLieuMau(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_QUESTS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_REWARDS")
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
            put("TotalXP", 1450)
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
            put("Category", "Thói quen")
            put("Organizer", "Trung Tâm Thông Tin Thư Viện")
            put("RewardXP", 30)
            put("RewardTrainingPoints", 3)
            put("StartTime", "08:00 – 17:00")
            put("Location", "Thư viện TT")
            put("Status", "DangMoDangKy")
        }
        db.insert(TABLE_QUESTS, null, quest1)
        db.insert(TABLE_QUESTS, null, quest2)
        db.insert(TABLE_QUESTS, null, quest3)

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
            put("RewardName", "Vé Phim CGV 2D")
            put("Category", "Vé 2D")
            put("Description", "Tất cả các rạp toàn quốc")
            put("XPCost", 350)
            put("StockQuantity", 20)
        }
        db.insert(TABLE_REWARDS, null, reward1)
        db.insert(TABLE_REWARDS, null, reward2)
        db.insert(TABLE_REWARDS, null, reward3)
        db.insert(TABLE_REWARDS, null, reward4)
    }
}
