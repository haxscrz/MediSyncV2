package com.medisync.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.medisync.data.model.Medicine
import com.medisync.data.model.MedicineTaken
import com.medisync.data.model.MedicineSchedule
import com.medisync.data.model.Prescription
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicineDao {
    @Query("SELECT * FROM medicines WHERE userId = :userId ORDER BY createdAt DESC")
    fun getAllMedicines(userId: String): Flow<List<Medicine>>

    @Query("SELECT * FROM medicines WHERE id = :id")
    suspend fun getMedicineById(id: Int): Medicine?

    @Insert
    suspend fun insertMedicine(medicine: Medicine): Long

    @Update
    suspend fun updateMedicine(medicine: Medicine)

    @Delete
    suspend fun deleteMedicine(medicine: Medicine)
}

@Dao
interface MedicineScheduleDao {
    @Query("SELECT * FROM medicine_schedule WHERE medicineId = :medicineId")
    fun getSchedulesForMedicine(medicineId: Int): Flow<List<MedicineSchedule>>

    @Query("SELECT * FROM medicine_schedule WHERE medicineId = :medicineId AND day = :day ORDER BY time")
    suspend fun getSchedulesForDay(medicineId: Int, day: Int): List<MedicineSchedule>

    @Insert
    suspend fun insertSchedule(schedule: MedicineSchedule): Long

    @Update
    suspend fun updateSchedule(schedule: MedicineSchedule)

    @Delete
    suspend fun deleteSchedule(schedule: MedicineSchedule)
}

@Dao
interface MedicineTakenDao {
    @Query("SELECT * FROM medicine_taken WHERE medicineId = :medicineId ORDER BY takenAt DESC")
    fun getTakenHistory(medicineId: Int): Flow<List<MedicineTaken>>

    @Query("SELECT * FROM medicine_taken WHERE medicineId = :medicineId AND takenAt BETWEEN :startTime AND :endTime")
    suspend fun getTakenBetween(medicineId: Int, startTime: Long, endTime: Long): List<MedicineTaken>

    @Insert
    suspend fun insertTaken(taken: MedicineTaken): Long

    @Delete
    suspend fun deleteTaken(taken: MedicineTaken)
}

@Dao
interface PrescriptionDao {
    @Query("SELECT * FROM prescriptions WHERE userId = :userId ORDER BY issueDate DESC")
    fun getAllPrescriptions(userId: String): Flow<List<Prescription>>

    @Query("SELECT * FROM prescriptions WHERE id = :id")
    suspend fun getPrescriptionById(id: String): Prescription?

    @Insert
    suspend fun insertPrescription(prescription: Prescription)

    @Update
    suspend fun updatePrescription(prescription: Prescription)

    @Delete
    suspend fun deletePrescription(prescription: Prescription)
}
