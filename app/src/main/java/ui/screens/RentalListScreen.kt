package ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.model.RentalDto
import org.w3c.dom.Text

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
    ) )
            }
        }
    }
}