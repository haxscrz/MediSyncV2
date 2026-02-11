package com.medisync.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medisync.data.model.Medicine
import com.medisync.data.model.MedicineSchedule
import com.medisync.data.model.MedicineTaken
import com.medisync.data.repository.MedicineRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MedicineViewModel @Inject constructor(
    private val medicineRepository: MedicineRepository
) : ViewModel() {

    private val _medicines = MutableStateFlow<List<Medicine>>(emptyList())
    val medicines: StateFlow<List<Medicine>> = _medicines

    private val _selectedMedicine = MutableStateFlow<Medicine?>(null)
    val selectedMedicine: StateFlow<Medicine?> = _selectedMedicine

    private val _medicineSchedules = MutableStateFlow<List<MedicineSchedule>>(emptyList())
    val medicineSchedules: StateFlow<List<MedicineSchedule>> = _medicineSchedules

    private val _takenHistory = MutableStateFlow<List<MedicineTaken>>(emptyList())
    val takenHistory: StateFlow<List<MedicineTaken>> = _takenHistory

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun loadMedicines(userId: String) {
        viewModelScope.launch {
            medicineRepository.getAllMedicines(userId).collect { medicines ->
                _medicines.value = medicines
            }
        }
    }

    fun addMedicine(medicine: Medicine, schedules: List<MedicineSchedule> = emptyList()) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                medicineRepository.addMedicine(medicine, schedules)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to add medicine"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateMedicine(medicine: Medicine) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                medicineRepository.updateMedicine(medicine)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to update medicine"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteMedicine(medicine: Medicine) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                medicineRepository.deleteMedicine(medicine)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to delete medicine"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun selectMedicine(medicineId: Int) {
        viewModelScope.launch {
            _selectedMedicine.value = medicineRepository.getMedicineById(medicineId)
            medicineRepository.getSchedulesForMedicine(medicineId).collect { schedules ->
                _medicineSchedules.value = schedules
            }
            _selectedMedicine.value?.let {
                medicineRepository.getTakenHistory(it.id).collect { history ->
                    _takenHistory.value = history
                }
            }
        }
    }

    fun markMedicineTaken(medicineId: Int, quantity: String, notes: String? = null) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                medicineRepository.markMedicineTaken(medicineId, quantity, notes)
                _errorMessage.value = null
                // Refresh history
                selectMedicine(medicineId)
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to mark medicine as taken"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
