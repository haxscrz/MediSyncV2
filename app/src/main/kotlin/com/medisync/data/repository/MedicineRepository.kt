package com.medisync.data.repository

import com.medisync.data.database.MedicineDao
import com.medisync.data.database.MedicineTakenDao
import com.medisync.data.database.MedicineScheduleDao
import com.medisync.data.database.PrescriptionDao
import com.medisync.data.model.Medicine
import com.medisync.data.model.MedicineTaken
import com.medisync.data.model.MedicineSchedule
import com.medisync.data.model.Prescription
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MedicineRepository @Inject constructor(
    private val medicineDao: MedicineDao,
    private val scheduleDao: MedicineScheduleDao,
    private val takenDao: MedicineTakenDao,
    private val prescriptionDao: PrescriptionDao
) {
    fun getAllMedicines(userId: String): Flow<List<Medicine>> =
        medicineDao.getAllMedicines(userId)

    suspend fun addMedicine(medicine: Medicine, schedules: List<MedicineSchedule> = emptyList()) =
        withContext(Dispatchers.IO) {
            val medicineId = medicineDao.insertMedicine(medicine).toInt()
            schedules.forEach { schedule ->
                scheduleDao.insertSchedule(schedule.copy(medicineId = medicineId))
            }
            medicineId
        }

    suspend fun updateMedicine(medicine: Medicine) = withContext(Dispatchers.IO) {
        medicineDao.updateMedicine(medicine)
    }

    suspend fun deleteMedicine(medicine: Medicine) = withContext(Dispatchers.IO) {
        medicineDao.deleteMedicine(medicine)
    }

    suspend fun getMedicineById(id: Int): Medicine? = withContext(Dispatchers.IO) {
        medicineDao.getMedicineById(id)
    }

    fun getSchedulesForMedicine(medicineId: Int): Flow<List<MedicineSchedule>> =
        scheduleDao.getSchedulesForMedicine(medicineId)

    suspend fun addSchedule(schedule: MedicineSchedule) = withContext(Dispatchers.IO) {
        scheduleDao.insertSchedule(schedule)
    }

    suspend fun markMedicineTaken(medicineId: Int, quantity: String, notes: String? = null) =
        withContext(Dispatchers.IO) {
            val taken = MedicineTaken(
                medicineId = medicineId,
                quantity = quantity,
                notes = notes
            )
            takenDao.insertTaken(taken)
        }

    fun getTakenHistory(medicineId: Int): Flow<List<MedicineTaken>> =
        takenDao.getTakenHistory(medicineId)

    suspend fun addPrescription(prescription: Prescription) = withContext(Dispatchers.IO) {
        prescriptionDao.insertPrescription(prescription)
    }

    fun getAllPrescriptions(userId: String): Flow<List<Prescription>> =
        prescriptionDao.getAllPrescriptions(userId)

    suspend fun getPrescriptionById(id: String): Prescription? = withContext(Dispatchers.IO) {
        prescriptionDao.getPrescriptionById(id)
    }
}
