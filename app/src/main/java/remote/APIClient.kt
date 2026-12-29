package remote

import data.local.TokenStorage
import okhttp3.Interceptor
import okhttp3.logging.HttpLoggingInterceptor

object ApiClient {
    // Emulator Android -> localhost PC: http://10.0.2.2:3000/api/
    // HP fisik + adb reverse tcp:3000 tcp:3000 -> http://127.0.0.1:3000/api/
    const val BASE_URL = "http://10.0.2.2:3000/api/"

    fun createService(tokenStorage: TokenStorage): KameraKuApiService {
        val authInterceptor = Interceptor { chain ->
            val requestBuilder = chain.request().newBuilder()
            val token = tokenStorage.getToken()
            if (!token.isNullOrBlank()) {
                requestBuilder.addHeader("Authorization", "Bearer $token")
            }
            chain.proceed(requestBuilder.build())
        }
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }
}