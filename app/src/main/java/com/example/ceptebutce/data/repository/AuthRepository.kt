package com.example.ceptebutce.data.repository

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object AuthRepository {
    private val _isUserLoggedIn = MutableStateFlow(false)
    val isUserLoggedIn = _isUserLoggedIn.asStateFlow()

    suspend fun login(email: String, pass: String): Boolean {
        delay(1000) // Simulate network
        return if (email.isNotEmpty() && pass.isNotEmpty()) {
            _isUserLoggedIn.value = true
            true
        } else {
            false
        }
    }

    fun logout() {
        _isUserLoggedIn.value = false
    }
}
