package ui.screens

import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("KameraKu - Alat") },
                actions = {
                    TextButton(onClick = onGoUnits) { Text("Unit") }
                    TextButton(onClick = onGoRentals) { Text("Sewa") }
                    TextButton(onClick = onLogout) { Text("Logout") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) { Text("+") }
        }
}