package ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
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
import data.model.RentalDto
import org.w3c.dom.Text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RentalListScreen(
    rentals: List<RentalDto>,
    onSearch: (String) -> Unit,
    onCreateClick: () -> Unit,
    onReturnRental: (RentalDto, condition: String) -> Unit,
    onBack: () -> Unit
) {
    var search by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Penyewaan") },
                navigationIcon = { TextButton(onClick = onBack)  { Text("Alat") } }
            )
        },
        floatingActionButton = { FloatingActionButton(onClick = onCreateClick)  { Text("+") } }
    ) { padding ->
        Column(Modifier.padding(padding).padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(rentals, key = { it.id }) { r ->
                    Column {
                        Text("#${r.id} ${r.customerName} (${r.status})", style = MaterialTheme.typography.titleMedium)
                        Text("Periode: ${r.startDate} s.d ${r.endDate}")
                        Text("Unit: ${r.items.joinToString { it.unitCode ?: it.unitId.toString()}}")
                        if (r.status == "ACTIVE") {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(onClick = { onReturnRental(r, "GOOD") }) { Text("Kembalikan (GOOD)") }
                                TextButton(onClick = { onReturnRental(r, "NEEDS_MAINTENANCE") }) { Text("Perlu Servis") }
                            }
                        }
                    }
                }
            }
        }
    }
}