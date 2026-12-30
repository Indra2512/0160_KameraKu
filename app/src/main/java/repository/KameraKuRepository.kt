package repository

import data.local.TokenStorage
import data.model.AdminDto
import data.model.LoginRequest
import data.model.RegisterRequest
import org.json.JSONObject
import remote.KameraKuApiService
import retrofit2.HttpException

class KameraKuRepository(
    private val api: KameraKuApiService,
    private val tokenStorage: TokenStorage
) {
    private fun parseError(e: Throwable): String {
        if (e is HttpException){
            val raw = e.response()?.errorBody()?.string()
            if (!raw.isNullOrBlank()) {
                return runCatching { JSONObject(raw).optString("message") }
                    .getOrNull()
                    ?.takeIf { it.isNotBlank() }
                    ?: "Error HTTP ${e.code()}"
            }
        }
        return e.message ?: "Terjadi kesalahan jaringan"
    }

    fun hasSavedToken(): Boolean = !tokenStorage.getToken().isNullOrBlank()

    suspend fun register(name: String, email: String, password: String): Result<String> =
        runCatching {
            val res = api.register(RegisterRequest(name, email, password))
            if (!res.success) error(res.message ?: "Registrasi gagal")
            res.message ?: "Registrasi admin berhasil"
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun  login(email: String, password: String): Result<AdminDto> =
        runCatching {
            val res = api.login(LoginRequest(email, password))
            val data = res.data ?: error(res.message ?: "Login gagal")
            tokenStorage.saveToken(data.token)
            data.admin
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun logout() {
        runCatching { api.logout() }
        tokenStorage.clearToken()
    }

}