package ui.screens

import androidx.compose.runtime.Composable
import data.model.EquipmentUnitDto

@Composable
fun RentalFormScreen(
    availableUnits: List<EquipmentUnitDto>,
    onSubmmit: (customerName: String, phone: String, startDaate: String, endDate: String, notes: String, unitIds: List<Long>) -> Unit,
    onCancel: () -> Unit
) {

}