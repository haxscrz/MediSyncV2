package com.medisync.util

import com.medisync.data.model.QRCodeData
import com.medisync.data.model.QRMedicine
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException

object QRCodeDecoder {
    private val gson = Gson()

    fun decodeQRCode(qrCodeString: String): QRCodeData? {
        return try {
            gson.fromJson(qrCodeString, QRCodeData::class.java)
        } catch (e: JsonSyntaxException) {
            Logger.e("Failed to decode QR code", e)
            null
        }
    }

    fun encodeQRCode(qrCodeData: QRCodeData): String {
        return gson.toJson(qrCodeData)
    }

    fun createSampleQRCode(): String {
        val sampleData = QRCodeData(
            prescriptionId = "RX123456789",
            medicines = listOf(
                QRMedicine(
                    name = "Aspirin",
                    dosage = "500mg",
                    frequency = "Twice daily",
                    duration = "2 weeks",
                    sideEffects = "May cause headache or stomach upset"
                ),
                QRMedicine(
                    name = "Amoxicillin",
                    dosage = "250mg",
                    frequency = "Three times daily",
                    duration = "7 days",
                    sideEffects = "May cause allergic reaction"
                )
            ),
            patientName = "John Doe",
            doctorName = "Dr. Jane Smith",
            issueDate = System.currentTimeMillis(),
            expiryDate = System.currentTimeMillis() + (90 * 24 * 60 * 60 * 1000) // 90 days
        )
        return encodeQRCode(sampleData)
    }
}
