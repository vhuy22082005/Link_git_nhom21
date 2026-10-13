package com.example.apphotngsinhvin

import android.os.StrictMode
import java.sql.Connection
import java.sql.DriverManager

object SQLServerConnect {
    private const val IP_MAYS = "10.0.2.2" // IP localhost đại diện cho máy tính trên Emulator
    private const val PORT = "1433"
    private const val DB_NAME = "CampusQuestDB"
    private const val USER_SQL = "sa"
    private const val PASS_SQL = "123456" // Mật khẩu sa SQL Server
    private const val INSTANCE_NAME = "MSSQLSERVER01"

    var lastError: String = ""

    fun ketNoi(): Connection? {
        var conn: Connection? = null
        val policy = StrictMode.ThreadPolicy.Builder().permitAll().build()
        StrictMode.setThreadPolicy(policy)
        lastError = ""

        try {
            Class.forName("net.sourceforge.jtds.jdbc.Driver")
        } catch (e: Exception) {
            lastError = "Lỗi nạp Driver jTDS: ${e.message}"
            return null
        }

        // Danh sách 4 định dạng URL kết nối linh hoạt
        val urls = arrayOf(
            "jdbc:jtds:sqlserver://$IP_MAYS:$PORT/$DB_NAME",
            "jdbc:jtds:sqlserver://$IP_MAYS/$DB_NAME;instance=$INSTANCE_NAME",
            "jdbc:jtds:sqlserver://$IP_MAYS:$PORT/$DB_NAME;instance=$INSTANCE_NAME",
            "jdbc:jtds:sqlserver://$IP_MAYS/$DB_NAME;instanceName=$INSTANCE_NAME"
        )

        for (url in urls) {
            try {
                conn = DriverManager.getConnection(url, USER_SQL, PASS_SQL)
                if (conn != null) {
                    lastError = ""
                    return conn
                }
            } catch (e: Exception) {
                lastError = e.message ?: e.toString()
            }
        }

        return conn
    }
}
