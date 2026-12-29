package data.model

import com.google.gson.annotations.SerializedName

data class RentalItemDto(
    @SerializedName("item_id") val itemId: Long? = null,
    @SerializedName("unit_id") val unitId: Long,
    @SerializedName("unit_code") val unitCode: String? = null,
    @SerializedName("equipment_name") val equipmentName: String? = null,
    @SerializedName("return_condition") val returnCondition: String? = null,
    @SerializedName("return_note") val returnNote: String? = null
)

data class RentalDto(
    val id: Long,
    @SerializedName("customer_name") val customerName: String,
    @SerializedName("customer_phone") val customerPhone: String? = null,
    @SerializedName("start_date") val startDate: String,
    @SerializedName("end_date") val endDate: String,
    @SerializedName("actual_return_date") val actualReturnDate: String? = null,
    val status: String,
    val notes: String? = null,
    val items: List<RentalItemDto> = emptyList()
)

data class CreateRentalRequest(
    @SerializedName("customer_name") val customerName: String,
    @SerializedName("customer_phone") val customerPhone: String? = null,
    @SerializedName("start_date") val startDate: String,
    @SerializedName("end_date") val endDate: String,
    val notes: String? = null,
    @SerializedName("unit_ids") val unitIds: List<Long>
)

data class ReturnItemRequest(
    @SerializedName("unit_id") val unitId: Long,
    @SerializedName("return_condition") val returnCondition: String = "GOOD",
    @SerializedName("return_note") val returnNote: String? = null
)

data class ReturnRentalRequest(
    @SerializedName("actual_return_date") val actualReturnDate: String? = null,
    val items: List<ReturnItemRequest>,
    val notes: String? = null
)