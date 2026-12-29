package data.model

import com.google.gson.annotations.SerializedName
import java.io.Serial

data class  EquipmentDto(
    val id: Long,
    val name: String,
    val category: String,
    val brand: String? = null,
    val description: String? = null,
    @SerializedName("total_units") val totalUnits: Int = 0,
    @SerializedName("available_units") val availableUnits: Int =0,
    @SerializedName("rented_units") val rentedUnits: Int = 0,
    @SerializedName("maintenance_units") val maintenanceUnits: Int = 0,
    val units: List<EquipmentUnitDto> = emptyList()
)

data class EquipmentRequest(
    val name: String,
    val category: String,
    val brand: String? = null,
    val description: String? = null
)