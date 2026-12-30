package remote

import android.R
import data.model.AdminDto
import data.model.ApiResponse
import data.model.CreateRentalRequest
import data.model.CreateUnitRequest
import data.model.EquipmentDto
import data.model.EquipmentRequest
import data.model.EquipmentUnitDto
import data.model.LoginData
import data.model.LoginRequest
import data.model.RegisterRequest
import data.model.RentalDto
import data.model.ReturnRentalRequest
import data.model.UpdateUnitRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface KameraKuApiService {
    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): ApiResponse<AdminDto>

    @POST("auth/login")
    suspend fun login(@Body body: LoginRequest): ApiResponse<LoginData>

    @POST("auth/logout")
    suspend fun logout(): ApiResponse<Any>

    @GET("equipments")
    suspend fun getEquipments(
        @Query("search") search: String? = null,
        @Query("category") category: String? = null
    ): ApiResponse<List<EquipmentDto>>

    @GET("equipments/{id}")
    suspend fun getEquipmentById(@Path("id") id: Long): ApiResponse<EquipmentDto>

    @POST("equipments")
    suspend fun createEquipment(@Body body: EquipmentRequest): ApiResponse<EquipmentDto>

    @PUT("equipments/{id}")
    suspend fun updateEquipment(
        @Path("id") id: Long,
        @Body body: EquipmentRequest
    ): ApiResponse<EquipmentDto>

    @DELETE("equipments/{id}")
    suspend fun deleteEquipment(@Path("id") id: Long): ApiResponse<EquipmentDto>

    @GET("equipments/units?list")
    suspend fun getUnits(
        @Query("search") search: String? = null,
        @Query("status") status: String? = null,
        @Query("equipment_id") equipmentId: Long? = null
    ): ApiResponse<List<EquipmentUnitDto>>

    @POST("equipments/units")
    suspend fun createUnit(@Body body: CreateUnitRequest): ApiResponse<EquipmentUnitDto>

    @PUT("equipments/units/{id}")
    suspend fun updateUnit(
        @Path("id") id: Long,
        @Body body: UpdateUnitRequest
    ): ApiResponse<EquipmentUnitDto>

    @DELETE("equipments/units/{id}")
    suspend fun deleteUnit(@Path("id") id: Long): ApiResponse<EquipmentUnitDto>

    @GET("rentals")
    suspend fun getRentals(
        @Query("search") search: String? = null,
        @Query("status") status: String? = null
    ): ApiResponse<List<RentalDto>>

    @POST("rentals")
    suspend fun createRental(@Body body: CreateRentalRequest): ApiResponse<RentalDto>

    @PATCH("rentals/{id}/return")
    suspend fun returnRental(
        @Path("id") id: Long,
        @Body body: ReturnRentalRequest
    ): ApiResponse<RentalDto>

    @DELETE("rentals/{id}")
    suspend fun deleteRental(@Path("id") id: Long): ApiResponse<RentalDto>
}