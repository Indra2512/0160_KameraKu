package repository

import data.local.TokenStorage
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

}