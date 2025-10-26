package com.example.battend

import androidx.room.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.*

// -----------------------------
// Data classes used in app
// -----------------------------

data class Student(
    val id: String,
    val name: String,
    val rfidTagId: String? = null,
    val parentPhone: String? = null,
    val rollNumber: String? = null,
    val qrCode: String? = null,
    val parentLanguage: String? = null,
    val photoUrl: String? = null,
    val lastAttendanceDate: String? = null,
    val consecutiveAbsentDays: Int? = null
)

data class AttendanceRecordData(
    val id: String,
    val classId: String,
    val date: String,
    val studentAttendance: Map<String, String>, // studentId -> "present"|"absent"|"late"
    val timestamp: Long,
    val photoProofs: Map<String, String>? = null,
    val duplicateAttempts: Map<String, Int>? = null,
    val deviceId: String? = null,
    val batteryLevel: Int? = null,
    val solarCharging: Boolean? = null
)

data class AppSettingsData(
    val rfidReadRange: Int = 5,
    val scanDuration: Int = 30,
    val autoSaveEnabled: Boolean = true,
    val parentNotificationsEnabled: Boolean = false,
    val photoProofEnabled: Boolean = true,
    val photoQuality: String = "medium",
    val solarPowerMode: Boolean = true,
    val batteryWarningLevel: Int = 20,
    val duplicateDetectionEnabled: Boolean = true,
    val duplicateWarningThreshold: Int = 2,
    val emergencyAlertEnabled: Boolean = true,
    val emergencyThresholdDays: Int = 3,
    val voiceCallsEnabled: Boolean = true,
    val defaultLanguage: String = "hindi",
    val cloudSyncEnabled: Boolean = false,
    val syncInterval: String = "weekly",
    val googleSheetsEnabled: Boolean = false,
    val qrCodeEnabled: Boolean = true,
    val barcodeEnabled: Boolean = true,
    val multiCardEnabled: Boolean = true
)

data class NotificationHistoryItemData(
    val id: String,
    val studentName: String,
    val parentPhone: String,
    val className: String,
    val date: String,
    val timestamp: Long,
    val status: String, // 'sent'|'failed'|'calling'|'call-completed'|'call-failed'
    val message: String,
    val type: String, // 'sms'|'voice-call'|'emergency-alert'|'event-reminder'
    val language: String? = null,
    val photoProofUrl: String? = null
)

data class DeviceStatusData(
    val isOnline: Boolean,
    val batteryLevel: Int,
    val solarCharging: Boolean,
    val sdCardSpace: Int,
    val lastSync: Long,
    val deviceId: String,
    val firmwareVersion: String
)

data class PhotoProofLogData(
    val id: String,
    val studentId: String,
    val studentName: String,
    val rfidTagId: String,
    val photoUrl: String,
    val timestamp: Long,
    val deviceId: String,
    val verified: Boolean,
    val flaggedAsProxy: Boolean? = false
)

data class ClassData(
    val id: String,
    val name: String,
    val subject: String? = null,
    val students: List<Student> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
)


// ----------------------
// Room Entities
// ----------------------

@Entity(tableName = "app_state")
data class AppStateEntity(
    @PrimaryKey val key: String,
    val json: String
)

@Entity(tableName = "classes")
data class ClassEntity(
    @PrimaryKey val id: String,
    val json: String
)

@Entity(tableName = "attendance_records")
data class AttendanceEntity(
    @PrimaryKey val id: String,
    val json: String
)

@Entity(tableName = "photo_proofs")
data class PhotoProofEntity(
    @PrimaryKey val id: String,
    val json: String
)

// -----------------------
// Type converters (Gson for lists/maps)
// -----------------------

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromStringList(value: String?): List<String>? {
        if (value == null) return null
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun stringListToString(list: List<String>?): String? {
        return gson.toJson(list)
    }

    @TypeConverter
    fun fromMap(value: String?): Map<String, Int>? {
        if (value == null) return null
        val type = object : TypeToken<Map<String, Int>>() {}.type
        return gson.fromJson(value, type)
    }

    @TypeConverter
    fun mapToString(map: Map<String, Int>?): String? {
        return gson.toJson(map)
    }
}
