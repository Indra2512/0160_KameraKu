package ui.screens

import data.model.EquipmentDto
import data.model.EquipmentUnitDto

@Composable
fun UnitListScreen(
    equipments: List<EquipmentDto>,
    units: List<EquipmentUnitDto>,
    onAddUnit: (equipmentId: Long, code: String, status: String, note: String) -> Unit,
    onUpdateUnit: (EquipmentUnitDto, status: String, note: String) -> Unit,
    onBack: () -> Unit
)