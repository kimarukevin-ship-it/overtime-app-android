package com.example.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface OvertimeDao {
    // Overtime Records
    @Query("SELECT * FROM overtime_records ORDER BY date DESC, id DESC")
    fun getAllOvertimeRecords(): Flow<List<OvertimeRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOvertimeRecord(record: OvertimeRecord)

    @Update
    suspend fun updateOvertimeRecord(record: OvertimeRecord)

    @Delete
    suspend fun deleteOvertimeRecord(record: OvertimeRecord)

    @Query("DELETE FROM overtime_records")
    suspend fun deleteAllOvertimeRecords()


    // Per Diem Records
    @Query("SELECT * FROM per_diem_records ORDER BY date DESC, id DESC")
    fun getAllPerDiemRecords(): Flow<List<PerDiemRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerDiemRecord(record: PerDiemRecord)

    @Update
    suspend fun updatePerDiemRecord(record: PerDiemRecord)

    @Delete
    suspend fun deletePerDiemRecord(record: PerDiemRecord)

    @Query("DELETE FROM per_diem_records")
    suspend fun deleteAllPerDiemRecords()


    // User Settings (One row only)
    @Query("SELECT * FROM user_settings WHERE id = 1 LIMIT 1")
    fun getUserSettings(): Flow<UserSettings?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserSettings(settings: UserSettings)
}
