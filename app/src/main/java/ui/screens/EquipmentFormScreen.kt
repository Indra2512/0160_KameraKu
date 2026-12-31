package ui.screens

import androidx.compose.runtime.Composable
import data.model.EquipmentDto

@Composable
fun EquipmentFormScreen(
    initial: EquipmentDto?,
    onSave: (name: String, category: String, brand: String, desc: String) -> Unit,
    onCancel: () -> Unit
) {

}