package com.medisync.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medisync.data.model.User
import com.medisync.data.remote.FirebaseService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val firebaseService: FirebaseService
) : ViewModel() {

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _isLoggedIn = MutableStateFlow(firebaseService.isUserLoggedIn())
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    init {
        loadCurrentUser()
    }

    fun signUpWithEmail(email: String, password: String, name: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = firebaseService.signUpWithEmail(email, password, name)
            result.onSuccess {
                _isLoggedIn.value = true
                loadCurrentUser()
            }.onFailure {
                _errorMessage.value = it.message ?: "Sign up failed"
            }
            
            _isLoading.value = false
        }
    }

    fun signInWithEmail(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = firebaseService.signInWithEmail(email, password)
            result.onSuccess {
                _isLoggedIn.value = true
                loadCurrentUser()
            }.onFailure {
                _errorMessage.value = it.message ?: "Sign in failed"
            }
            
            _isLoading.value = false
        }
    }

    fun resetPassword(email: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = firebaseService.resetPassword(email)
            result.onSuccess {
                _errorMessage.value = "Password reset email sent"
            }.onFailure {
                _errorMessage.value = it.message ?: "Failed to reset password"
            }
            
            _isLoading.value = false
        }
    }

    fun signOut() {
        firebaseService.signOut()
        _isLoggedIn.value = false
        _currentUser.value = null
    }

    private fun loadCurrentUser() {
        viewModelScope.launch {
            _currentUser.value = firebaseService.getCurrentUser()
        }
    }

    fun updateUserProfile(user: User) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            val result = firebaseService.updateUserProfile(user)
            result.onSuccess {
                _currentUser.value = user
            }.onFailure {
                _errorMessage.value = it.message ?: "Failed to update profile"
            }
            
            _isLoading.value = false
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
