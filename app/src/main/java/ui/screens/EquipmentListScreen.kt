package ui.screens

import androidx.compose.runtime.Composable
import data.model.EquipmentDto

@Composable
fun EquipmentListScreen(
    equipments: List<EquipmentDto>,
    onSearch: (String) -> Unit,
    onAddClick: () -> Unit,
    onEditClick: (EquipmentDto) -> Unit,
    onDeleteClick: (Long) -> Unit,
    onGoUnits: () -> Unit,
    onGoRentals: () -> Unit,
    onLogout: () -> Unit
) {

}