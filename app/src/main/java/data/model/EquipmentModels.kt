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

data class EquipmentUnitDto(
    val id: Long,
    @SerializedName("equipment_id") val equipmentId: Long,
    @SerializedName("unit_code") val unitCode: String,
    val status: String,
    @SerializedName("condition_note") val conditionNote: String? = null,
    @SerializedName("equipment_name") val equipmentName: String? = null
)

data class CreateUnitRequest(
    @SerializedName("equipment_id") val equipmentId: Long,
    @SerializedName("unit_code") val unitCode: String,
    val status: String = "AVAILABLE",
    @SerializedName("condition_note") val conditionNote: String? = null
)

data class UpdateUnitRequest(
    @SerializedName("unit_code") val unitCode: String,
    val status: String,
    @SerializedName("condition_note") val conditionNote: String? = null
)