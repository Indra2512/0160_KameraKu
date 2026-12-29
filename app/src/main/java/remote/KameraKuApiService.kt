package remote

import android.R
import data.model.AdminDto
import data.model.ApiResponse
import data.model.EquipmentDto
import data.model.LoginData
import data.model.LoginRequest
import data.model.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface KameraKuApiService {
    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): ApiResponse<AdminDto>

    @POST("auth/login")
    suspend fun login(@Body body: LoginRequest): ApiResponse<LoginData>

    @POST("auth/logout")
    suspend fun logout(): ApiResponse<Any>

    @GET("equipments")
    suspend fun getEqupments(
        @Query("search") search: String? = null,
        @Query("category") category: String? = null
    ): ApiResponse<List<EquipmentDto>>

}