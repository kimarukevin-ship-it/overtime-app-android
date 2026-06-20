package com.example.data.repository

import com.example.data.database.OvertimeDao
import com.example.data.database.OvertimeRecord
import com.example.data.database.PerDiemRecord
import com.example.data.database.UserSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class OvertimeRepository(private val dao: OvertimeDao) {
    val allOvertimeRecords: Flow<List<OvertimeRecord>> = dao.getAllOvertimeRecords()
    val allPerDiemRecords: Flow<List<PerDiemRecord>> = dao.getAllPerDiemRecords()
    val userSettings: Flow<UserSettings?> = dao.getUserSettings()

    suspend fun insertOvertime(record: OvertimeRecord) {
        dao.insertOvertimeRecord(record)
    }

    suspend fun updateOvertime(record: OvertimeRecord) {
        dao.updateOvertimeRecord(record)
    }

    suspend fun deleteOvertime(record: OvertimeRecord) {
        dao.deleteOvertimeRecord(record)
    }

    suspend fun deleteAllOvertime() {
        dao.deleteAllOvertimeRecords()
    }

    suspend fun insertPerDiem(record: PerDiemRecord) {
        dao.insertPerDiemRecord(record)
    }

    suspend fun updatePerDiem(record: PerDiemRecord) {
        dao.updatePerDiemRecord(record)
    }

    suspend fun deletePerDiem(record: PerDiemRecord) {
        dao.deletePerDiemRecord(record)
    }

    suspend fun deleteAllPerDiem() {
        dao.deleteAllPerDiemRecords()
    }

    suspend fun updateUserSettings(settings: UserSettings) {
        dao.insertUserSettings(settings)
    }

    suspend fun seedDatabaseIfEmpty() {
        // Check Settings
        val currentSettings = dao.getUserSettings().first()
        if (currentSettings == null) {
            dao.insertUserSettings(UserSettings())
        }

        // Check Overtime
        val currentOvertime = dao.getAllOvertimeRecords().first()
        if (currentOvertime.isEmpty()) {
            val defaultOvertime = listOf(
                OvertimeRecord(location = "Moi Avenue PM", date = "22/03/2026", typeOfDay = "Weekend", startTime = "14:00", endTime = "22:00", hours = 8.0),
                OvertimeRecord(location = "Thika PM", date = "24/03/2026", typeOfDay = "Weekday", startTime = "17:30", endTime = "00:00", hours = 6.5),
                OvertimeRecord(location = "Bomas PM", date = "27/03/2026", typeOfDay = "Weekday", startTime = "17:30", endTime = "00:00", hours = 6.5),
                OvertimeRecord(location = "Sarit PM", date = "28/03/2026", typeOfDay = "Weekend", startTime = "17:30", endTime = "00:00", hours = 6.5),
                OvertimeRecord(location = "Kimathi PM", date = "31/03/2026", typeOfDay = "Weekday", startTime = "17:30", endTime = "00:00", hours = 6.5),
                OvertimeRecord(location = "Embu Shop", date = "27/04/2026", typeOfDay = "Weekday", startTime = "17:00", endTime = "23:30", hours = 6.5),
                OvertimeRecord(location = "Garissa shop", date = "27/04/2026", typeOfDay = "Weekday", startTime = "17:00", endTime = "22:30", hours = 5.5),
                OvertimeRecord(location = "Safaricom HQ2", date = "10/05/2026", typeOfDay = "Weekend", startTime = "12:00", endTime = "19:00", hours = 7.0),
                OvertimeRecord(location = "Kitui Shop", date = "11/05/2026", typeOfDay = "Weekday", startTime = "17:30", endTime = "23:00", hours = 5.5),
                OvertimeRecord(location = "Kitui Shop", date = "12/05/2026", typeOfDay = "Weekday", startTime = "17:30", endTime = "23:00", hours = 5.5),
                OvertimeRecord(location = "Machakos shop", date = "13/05/2026", typeOfDay = "Weekday", startTime = "17:00", endTime = "00:00", hours = 7.0),
                OvertimeRecord(location = "Machakos shop", date = "14/05/2026", typeOfDay = "Weekday", startTime = "17:30", endTime = "00:00", hours = 6.5),
                OvertimeRecord(location = "Safaricom HQ2", date = "24/05/2026", typeOfDay = "Weekend", startTime = "12:00", endTime = "19:00", hours = 7.0),
                OvertimeRecord(location = "Kitengela shop", date = "03/06/2026", typeOfDay = "Weekday", startTime = "17:00", endTime = "01:00", hours = 8.0),
                OvertimeRecord(location = "BBS Mall shop", date = "04/06/2026", typeOfDay = "Weekday", startTime = "17:00", endTime = "01:00", hours = 8.0)
            )
            for (record in defaultOvertime) {
                dao.insertOvertimeRecord(record)
            }
        }

        // Check Per Diem
        val currentPerDiem = dao.getAllPerDiemRecords().first()
        if (currentPerDiem.isEmpty()) {
            val defaultPerDiem = listOf(
                PerDiemRecord(location = "Embu Shop", date = "27/04/2026", amount = 1500.0),
                PerDiemRecord(location = "Garissa shop", date = "27/04/2026", amount = 1500.0),
                PerDiemRecord(location = "Garissa shop", date = "28/04/2026", amount = 1500.0),
                PerDiemRecord(location = "Garissa shop", date = "29/04/2025", amount = 1500.0),
                PerDiemRecord(location = "Kitui Shop", date = "11/05/2026", amount = 1500.0),
                PerDiemRecord(location = "Kitui Shop", date = "12/05/2026", amount = 1500.0),
                PerDiemRecord(location = "Machakos shop", date = "13/05/2026", amount = 1500.0),
                PerDiemRecord(location = "Machakos shop", date = "14/05/2026", amount = 1500.0)
            )
            for (record in defaultPerDiem) {
                dao.insertPerDiemRecord(record)
            }
        }
    }
}
