package com.medisync.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "medicines")
data class Medicine(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val dosage: String,
    val frequency: String, // "Once daily", "Twice daily", "Every 6 hours", etc.
    val prescriptionId: String? = null,
    val description: String? = null,
    val sideEffects: String? = null,
    val userId: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "medicine_schedule")
data class MedicineSchedule(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val medicineId: Int,
    val time: String, // "08:00", "14:00", etc.
    val day: Int = 0, // 0-7: 0 = all days, 1-7 = specific days
    val isCompleted: Boolean = false,
    val completedAt: Long? = null
)

@Entity(tableName = "medicine_taken")
data class MedicineTaken(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val medicineId: Int,
    val takenAt: Long = System.currentTimeMillis(),
    val quantity: String,
    val notes: String? = null
)

@Entity(tableName = "prescriptions")
data class Prescription(
    @PrimaryKey
    val id: String, // QR code ID
    val patientName: String,
    val doctorName: String,
    val medicines: String, // JSON serialized medicines
    val issueDate: Long,
    val expiryDate: Long,
    val notes: String? = null,
    val userId: String
)

data class MedicineWithSchedule(
    val medicine: Medicine,
    val schedules: List<MedicineSchedule>
)
