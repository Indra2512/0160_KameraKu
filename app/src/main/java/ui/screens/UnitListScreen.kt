package ui.screens

import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.model.EquipmentDto
import data.model.EquipmentUnitDto

@Composable
fun UnitListScreen(
    equipments: List<EquipmentDto>,
    units: List<EquipmentUnitDto>,
    onAddUnit: (equipmentId: Long, code: String, status: String, note: String) -> Unit,
    onUpdateUnit: (EquipmentUnitDto, status: String, note: String) -> Unit,
    onBack: () -> Unit
) {
    var code by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var selectedEquipmentId by remember { mutableStateOf(equipments.firstOrNull()?.id ?: 1L) }

    Column(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Unit Fisik & Perawatan", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = onBack) { Text("Kembali") }
        }
        OutlinedTextField(value = code, onValueChange = { code = it }, label = { Text("Kode Unit (mis. CAM-01)") }, Modifier.fillMaxWidth())
        OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Catatan Kondisi / Perawatan") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            if (code.isNotBlank()) {
                onAddUnit(selectedEquipmentId, code.trim(), "AVAILABLE", note.trim())
                code = ""
                note = ""
            }
        }) { Text("Tambah Unit") }
        
    }
}