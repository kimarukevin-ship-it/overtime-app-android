package com.example.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "overtime_records")
data class OvertimeRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val location: String,
    val date: String, // format: "DD/MM/YYYY" or "YYYY-MM-DD"
    val typeOfDay: String, // "Weekday" or "Weekend"
    val startTime: String, // "HH:mm"
    val endTime: String, // "HH:mm"
    val hours: Double // Decimal hours, e.g. 6.5
)

@Entity(tableName = "per_diem_records")
data class PerDiemRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val location: String,
    val date: String,
    val amount: Double // Usually 1500.0 as per sheet
)

@Entity(tableName = "user_settings")
data class UserSettings(
    @PrimaryKey val id: Int = 1, // Single row settings
    val hourlyRate: Double = 500.0, // Hourly rate in KES or user currency
    val employeeName: String = "Kevin Kimaru" // Default employee name from Excel sheet
)
