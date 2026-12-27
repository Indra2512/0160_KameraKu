package data.model

data class ApiResponse<T>(
    val success: Boolean,
    val message: String? = null,
    val data: T? = null
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AdminDto(
    val id: Long,
    val name: String,
    val email: String
)

data class LoginData(
    val token: String,
    val admin: AdminDto
)