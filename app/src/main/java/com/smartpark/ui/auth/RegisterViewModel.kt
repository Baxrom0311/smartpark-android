package com.smartpark.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegisterUiState(
    val phone: String = "",
    val password: String = "",
    val fullName: String = "",
    val loading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterUiState())
    val state: StateFlow<RegisterUiState> = _state.asStateFlow()

    fun onPhoneChange(v: String) = _state.update { it.copy(phone = v, error = null) }
    fun onPasswordChange(v: String) = _state.update { it.copy(password = v, error = null) }
    fun onFullNameChange(v: String) = _state.update { it.copy(fullName = v, error = null) }

    fun submit() {
        val s = _state.value
        if (s.loading) return
        when {
            s.phone.isBlank() -> {
                _state.update { it.copy(error = "Telefon majburiy") }; return
            }
            s.password.length < 6 -> {
                _state.update { it.copy(error = "Parol kamida 6 ta belgi") }; return
            }
            s.fullName.isBlank() -> {
                _state.update { it.copy(error = "Ism majburiy") }; return
            }
        }
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            val result = repository.register(s.phone.trim(), s.password, s.fullName.trim())
            result.fold(
                onSuccess = { _state.update { it.copy(loading = false, success = true) } },
                onFailure = { e ->
                    _state.update { it.copy(loading = false, error = e.message ?: "Xatolik") }
                }
            )
        }
    }

    fun consumeSuccess() = _state.update { it.copy(success = false) }
}
