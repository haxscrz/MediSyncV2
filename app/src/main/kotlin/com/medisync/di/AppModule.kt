package com.medisync.di

import android.content.Context
import androidx.room.Room
import com.medisync.data.database.MediSyncDatabase
import com.medisync.data.network.MediSyncApiService
import com.medisync.data.remote.FirebaseService
import com.medisync.data.repository.MedicineRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.squareup.retrofit2.Retrofit
import com.squareup.retrofit2.converter.gson.GsonConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MediSyncDatabase {
        return Room.databaseBuilder(
            context,
            MediSyncDatabase::class.java,
            "medisync_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideMedicineRepository(database: MediSyncDatabase): MedicineRepository {
        return MedicineRepository(
            medicineDao = database.medicineDao(),
            scheduleDao = database.medicineScheduleDao(),
            takenDao = database.medicineTakenDao(),
            prescriptionDao = database.prescriptionDao()
        )
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.medisync.example.com/") // Replace with actual API endpoint
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): MediSyncApiService {
        return retrofit.create(MediSyncApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth.getInstance()
    }

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore {
        return FirebaseFirestore.getInstance()
    }

    @Provides
    @Singleton
    fun provideFirebaseService(auth: FirebaseAuth, firestore: FirebaseFirestore): FirebaseService {
        return FirebaseService(auth, firestore)
    }
}
