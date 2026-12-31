package viewmodel

data class AuthUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val message: String? = null,
    val error: String? = null
)

