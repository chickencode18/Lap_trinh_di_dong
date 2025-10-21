package com.example.bt2

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class Model (
    val email : String = "",
    val otp : String = "",
    val password : String = "",
    val confirm : String = ""
)

class ForgotView : ViewModel() {
    var state by mutableStateOf(Model())
        private set

    fun setEmail(v: String) { state = state.copy(email = v) }
    fun setOtp(v: String) { state = state.copy(otp = v) }
    fun setPassword(pw: String, cf: String) { state = state.copy(password = pw, confirm = cf) }
}