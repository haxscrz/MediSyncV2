package com.medisync.data.network

import retrofit2.http.GET
import retrofit2.http.Query
import com.medisync.data.model.Pharmacy
import com.medisync.data.model.HealthVideo
import com.medisync.data.model.HealthTip

interface MediSyncApiService {
    
    @GET("api/pharmacies/nearby")
    suspend fun getNearbyPharmacies(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("radius") radiusKm: Float = 5f
    ): List<Pharmacy>

    @GET("api/health/videos")
    suspend fun getHealthVideos(
        @Query("category") category: String? = null,
        @Query("limit") limit: Int = 20
    ): List<HealthVideo>

    @GET("api/health/tips")
    suspend fun getHealthTips(
        @Query("category") category: String? = null,
        @Query("limit") limit: Int = 10
    ): List<HealthTip>

    @GET("api/health/recommend-videos")
    suspend fun getRecommendedVideos(
        @Query("conditions") conditions: String, // comma-separated
        @Query("medicines") medicines: String, // comma-separated
        @Query("limit") limit: Int = 15
    ): List<HealthVideo>
}
