package com.medisync.data.model

data class Pharmacy(
    val id: String,
    val name: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val distance: Float, // in km
    val rating: Float,
    val openHours: String,
    val phone: String,
    val website: String? = null,
    val imageUrl: String? = null
)

data class HealthVideo(
    val id: String,
    val title: String,
    val description: String,
    val videoUrl: String,
    val platform: String, // YouTube, TikTok, Facebook
    val category: String,
    val duration: Int, // in seconds
    val thumbnail: String? = null,
    val relevanceScore: Float = 0f
)

data class HealthTip(
    val id: String,
    val title: String,
    val content: String,
    val category: String,
    val createdAt: Long
)

data class User(
    val uid: String,
    val name: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val photoUrl: String? = null,
    val medicineAllergies: List<String> = emptyList(),
    val medicalConditions: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
)

data class QRCodeData(
    val prescriptionId: String,
    val medicines: List<QRMedicine>,
    val patientName: String,
    val doctorName: String,
    val issueDate: Long,
    val expiryDate: Long
)

data class QRMedicine(
    val name: String,
    val dosage: String,
    val frequency: String,
    val duration: String? = null,
    val sideEffects: String? = null
)
