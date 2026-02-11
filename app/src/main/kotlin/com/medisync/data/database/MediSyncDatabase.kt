package com.medisync.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.medisync.data.model.Medicine
import com.medisync.data.model.MedicineTaken
import com.medisync.data.model.MedicineSchedule
import com.medisync.data.model.Prescription

@Database(
    entities = [
        Medicine::class,
        MedicineSchedule::class,
        MedicineTaken::class,
        Prescription::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MediSyncDatabase : RoomDatabase() {
    abstract fun medicineDao(): MedicineDao
    abstract fun medicineScheduleDao(): MedicineScheduleDao
    abstract fun medicineTakenDao(): MedicineTakenDao
    abstract fun prescriptionDao(): PrescriptionDao
}
