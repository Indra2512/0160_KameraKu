package repository

import data.local.TokenStorage
import data.model.AdminDto
import data.model.CreateRentalRequest
import data.model.CreateUnitRequest
import data.model.EquipmentDto
import data.model.EquipmentRequest
import data.model.EquipmentUnitDto
import data.model.LoginRequest
import data.model.RegisterRequest
import data.model.RentalDto
import data.model.ReturnRentalRequest
import data.model.UpdateUnitRequest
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

    suspend fun getEquipments(search: String? = null): Result<List<EquipmentDto>> =
        runCatching<KameraKuRepository, List<EquipmentDto>> {
            api.getEquipments(search = search?.ifBlank { null }).data ?: emptyList()
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun createEquipment(req: EquipmentRequest): Result<EquipmentDto> =
        runCatching {
            api.createEquipment(req).data ?: error("gagal menambah alat")
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun updateEquipment(id: Long, req: EquipmentRequest): Result<EquipmentDto> =
        runCatching {
            api.updateEquipment(id, req).data ?: error("gagal mengubah alat")
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun deleteEquipment(id: Long): Result<Unit> =
        runCatching {
            val res = api.deleteEquipment(id)
            if (!res.success) error(res.message ?: "gagal menghapus alat")
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun getUnits(status: String? = null, search: String? = null): Result<List<EquipmentUnitDto>> =
        runCatching {
            api.getUnits(
                search = search?.ifBlank { null },
                status = status?.ifBlank { null }
            ).data ?: emptyList()
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun createUnit(req: CreateUnitRequest): Result<EquipmentUnitDto> =
        runCatching {
            api.createUnit(req).data ?: error("gagal menambah unit")
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun updateUnit(id: Long, req: UpdateUnitRequest): Result<EquipmentUnitDto> =
        runCatching {
            api.updateUnit(id, req).data ?: error("Gagal memperbarui unit")
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun getRentals(status: String? = null, search: String? = null): Result<List<RentalDto>> =
        runCatching {
            api.getRentals(
                search = search?.ifBlank { null },
                status = status?.ifBlank { null }
            ).data ?: emptyList()
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun createRental(req: CreateRentalRequest): Result<RentalDto> =
        runCatching {
            api.createRental(req).data ?: error("Gagal mencatat penyewaan")
        }.recoverCatching { throw Exception(parseError(it)) }

    suspend fun returnRental(id: Long, req: ReturnRentalRequest): Result<RentalDto> =
        runCatching {
            api.returnRental(id, req).data ?: error("Gagal memproses pengembalian")
        }.recoverCatching { throw Exception(parseError(it)) }



}