package ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.model.EquipmentDto

@OptIn(ExperimentalMaterial3Api::class)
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
    ) { padding ->
        Column(Modifier.padding(padding).padding(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Cari alat / kode unit") },
                    modifier = Modifier.weight(1f)
                )
                Button(onClick = { onSearch(query) }) { Text("Cari") }
            }
            Spacer(Modifier.height(10.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(equipments, key = { it.id }) { item ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                "${item.name} (${item.category})",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text("Brand: ${item.brand ?: "-"}")
                            Text("Unit: ${item.availableUnits} tersedia / ${item.totalUnits} total | Maintenance: ${item.maintenanceUnits}")
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(onClick = { onEditClick(item) }) { Text("Edit") }
                                TextButton(onClick = { onDeleteClick(item.id) }) { Text("Hapus") }
                            }
                        }
                    }
                }
            }
        }
    }
}