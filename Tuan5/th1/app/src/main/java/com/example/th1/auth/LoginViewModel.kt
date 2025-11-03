package com.example.th1.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

sealed interface LoginUiState {
    object Idle : LoginUiState
    object Loading : LoginUiState
    object Success : LoginUiState
    data class Error(val message: String) : LoginUiState
}

class LoginViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()

    private val _ui = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val ui: StateFlow<LoginUiState> = _ui

    fun startSignIn() { _ui.value = LoginUiState.Loading }

    fun signInWithIdToken(idToken: String) = viewModelScope.launch {
        try {
            val cred = GoogleAuthProvider.getCredential(idToken, null)
            auth.signInWithCredential(cred).await()
            _ui.value = LoginUiState.Success
        } catch (e: Exception) {
            _ui.value = LoginUiState.Error(e.message ?: "Đăng nhập thất bại")
            _ui.value = LoginUiState.Idle
        }
    }

    fun signOut() {
        auth.signOut()
        _ui.value = LoginUiState.Idle
    }
}
