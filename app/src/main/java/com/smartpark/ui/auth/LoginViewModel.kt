package com.smartpark.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.AuthRepository
import com.smartpark.data.UserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val phone: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val error: String? = null,
    val session: UserSession? = null
)

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    fun onPhoneChange(value: String) = _state.update { it.copy(phone = value, error = null) }
    fun onPasswordChange(value: String) = _state.update { it.copy(password = value, error = null) }

    fun submit() {
        val current = _state.value
        if (current.loading) return
        if (current.phone.isBlank() || current.password.isBlank()) {
            _state.update { it.copy(error = "Telefon va parol majburiy") }
            return
        }
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            val result = repository.login(current.phone.trim(), current.password)
            result.fold(
                onSuccess = { session ->
                    _state.update { it.copy(loading = false, session = session) }
                },
                onFailure = { err ->
                    _state.update { it.copy(loading = false, error = err.message ?: "Xatolik") }
                }
            )
        }
    }

    fun consumeSession() = _state.update { it.copy(session = null) }
}
