package ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import data.model.EquipmentUnitDto

@Composable
fun RentalFormScreen(
    availableUnits: List<EquipmentUnitDto>,
    onSubmmit: (customerName: String, phone: String, startDaate: String, endDate: String, notes: String, unitIds: List<Long>) -> Unit,
    onCancel: () -> Unit
) {
    var customerName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("2026-12-28") }
    var endDate by remember { mutableStateOf("2026-12-30") }
    var notes by remember { mutableStateOf("") }
    val selectedIds = remember { mutableStateListOf<Long>() }
}