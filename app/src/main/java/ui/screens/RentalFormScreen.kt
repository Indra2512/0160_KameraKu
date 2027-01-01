package ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Catat Penyewaan", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(value = customerName, onValueChange = { customerName = it }, label = { Text("Nama Penyewa") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("No. HP") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = startDate, onValueChange = { startDate = it }, label = { Text("Tanggal Mulai (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = endDate, onValueChange = { endDate = it }, label = { Text("Tanggal Selesai (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Catatan") }, modifier = Modifier.fillMaxWidth())

        Text("Pilih Unit (AVAILABLE):")
        LazyColumn(Modifier.weight(1f)) {
            items(availableUnits, key = { it.id }) { unit ->
                val checked = unit.id in selectedIds
                Row(Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = {
                            if (it) selectedIds.add(unit.id) else selectedIds.remove(unit.id)
                        }
                    )
                    Text("${unit.unitCode} - ${unit.equipmentName ?: ""}", modifier = Modifier.padding(top = 12.dp))
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                onSubmmit(customerName.trim(), phone.trim(), startDate.trim(), endDate.trim(), notes.trim(), selectedIds.toList())
            }) { Text("Simpan Sewa") }
            OutlinedButton(onClick = onCancel) { Text("Batal") }
        }
    }
}