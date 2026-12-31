package viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import repository.KameraKuRepository

data class AuthUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val message: String? = null,
    val error: String? = null
)

class AuthViewModel(private val repo: KameraKuRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(AuthUiState(isAuthenticated = repo.hasSavedToken()))
    val uiState: StateFlow<AuthUiState> = _uiState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            repo.login(email, password)
                .onSuccess { admin ->
                    _uiState.value = AuthUiState(
                        isAuthenticated = true,
                        message = "Selamat datang, ${admin.name}"
                    )
                }
                .onFailure { e ->
                    _uiState.value = AuthUiState(error = e.message)
                }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            repo.register(name, email, password)
                .onSuccess { msg ->
                    _uiState.value = AuthUiState(message = msg)
                }
                .onFailure { e ->
                    _uiState.value = AuthUiState(error = e.message)
                }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repo.logout()
            _uiState.value = AuthUiState(isAuthenticated = false)
        }
    }

    fun clearFeedback() {
        _uiState.value = _uiState.value.copy(message = null, error = null)
    }
}

