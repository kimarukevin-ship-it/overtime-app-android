package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.database.OvertimeRecord
import com.example.data.database.PerDiemRecord
import com.example.data.database.UserSettings
import com.example.data.repository.OvertimeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class OvertimeViewModel(private val repository: OvertimeRepository) : ViewModel() {

    init {
        // Automatically pre-populate default records from the Excel sheet on the first launch
        viewModelScope.launch {
            repository.seedDatabaseIfEmpty()
        }
    }

    val overtimeRecords: StateFlow<List<OvertimeRecord>> = repository.allOvertimeRecords
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val perDiemRecords: StateFlow<List<PerDiemRecord>> = repository.allPerDiemRecords
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val settings: StateFlow<UserSettings> = repository.userSettings
        .map { it ?: UserSettings() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserSettings()
        )

    // Overtime actions
    fun addOvertimeRecord(
        location: String,
        date: String,
        typeOfDay: String,
        startTime: String,
        endTime: String
    ) {
        viewModelScope.launch {
            val calculatedHours = calculateHoursBetween(startTime, endTime)
            val record = OvertimeRecord(
                location = location.trim(),
                date = date.trim(),
                typeOfDay = typeOfDay,
                startTime = startTime.trim(),
                endTime = endTime.trim(),
                hours = calculatedHours
            )
            repository.insertOvertime(record)
        }
    }

    fun deleteOvertimeRecord(record: OvertimeRecord) {
        viewModelScope.launch {
            repository.deleteOvertime(record)
        }
    }

    fun clearAllOvertime() {
        viewModelScope.launch {
            repository.deleteAllOvertime()
        }
    }

    // Per Diem actions
    fun addPerDiemRecord(location: String, date: String, amount: Double) {
        viewModelScope.launch {
            val record = PerDiemRecord(
                location = location.trim(),
                date = date.trim(),
                amount = amount
            )
            repository.insertPerDiem(record)
        }
    }

    fun deletePerDiemRecord(record: PerDiemRecord) {
        viewModelScope.launch {
            repository.deletePerDiem(record)
        }
    }

    fun clearAllPerDiem() {
        viewModelScope.launch {
            repository.deleteAllPerDiem()
        }
    }

    // Settings actions
    fun updateHourlyRate(rate: Double) {
        viewModelScope.launch {
            val current = settings.value
            repository.updateUserSettings(current.copy(hourlyRate = rate))
        }
    }

    fun updateEmployeeName(name: String) {
        viewModelScope.launch {
            val current = settings.value
            repository.updateUserSettings(current.copy(employeeName = name.trim()))
        }
    }

    // Helper functions
    private fun calculateHoursBetween(startTime: String, endTime: String): Double {
        return try {
            val startParts = startTime.split(":")
            val endParts = endTime.split(":")
            if (startParts.size != 2 || endParts.size != 2) return 0.0

            val startHours = startParts[0].toInt()
            val startMinutes = startParts[1].toInt()
            val endHours = endParts[0].toInt()
            val endMinutes = endParts[1].toInt()

            val startTotalMinutes = startHours * 60 + startMinutes
            var endTotalMinutes = endHours * 60 + endMinutes

            // If the work shift passes midnight (e.g. 17:00 to 01:00)
            if (endTotalMinutes < startTotalMinutes) {
                endTotalMinutes += 24 * 60
            }

            val differenceMinutes = endTotalMinutes - startTotalMinutes
            val rawHours = differenceMinutes / 60.0

            // Round to 2 decimal places
            (rawHours * 100.0).roundToInt() / 100.0
        } catch (e: Exception) {
            0.0
        }
    }
}

class OvertimeViewModelFactory(private val repository: OvertimeRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OvertimeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return OvertimeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
