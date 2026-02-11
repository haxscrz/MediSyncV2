package com.medisync.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medisync.data.model.Pharmacy
import com.medisync.data.model.HealthVideo
import com.medisync.data.model.HealthTip
import com.medisync.data.network.MediSyncApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HealthViewModel @Inject constructor(
    private val apiService: MediSyncApiService
) : ViewModel() {

    private val _nearbyPharmacies = MutableStateFlow<List<Pharmacy>>(emptyList())
    val nearbyPharmacies: StateFlow<List<Pharmacy>> = _nearbyPharmacies

    private val _healthVideos = MutableStateFlow<List<HealthVideo>>(emptyList())
    val healthVideos: StateFlow<List<HealthVideo>> = _healthVideos

    private val _recommendedVideos = MutableStateFlow<List<HealthVideo>>(emptyList())
    val recommendedVideos: StateFlow<List<HealthVideo>> = _recommendedVideos

    private val _healthTips = MutableStateFlow<List<HealthTip>>(emptyList())
    val healthTips: StateFlow<List<HealthTip>> = _healthTips

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun searchNearbyPharmacies(latitude: Double, longitude: Double, radiusKm: Float = 5f) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null
                _nearbyPharmacies.value = apiService.getNearbyPharmacies(latitude, longitude, radiusKm)
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to fetch pharmacies"
                _nearbyPharmacies.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun fetchHealthVideos(category: String? = null) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null
                _healthVideos.value = apiService.getHealthVideos(category)
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to fetch videos"
                _healthVideos.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun fetchRecommendedVideos(conditions: String, medicines: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null
                _recommendedVideos.value = apiService.getRecommendedVideos(conditions, medicines)
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to fetch recommendations"
                _recommendedVideos.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun fetchHealthTips(category: String? = null) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null
                _healthTips.value = apiService.getHealthTips(category)
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to fetch tips"
                _healthTips.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
