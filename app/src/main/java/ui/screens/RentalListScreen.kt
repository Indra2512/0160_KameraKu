package ui.screens

import androidx.compose.runtime.Composable
import data.model.RentalDto

@Composable
fun RentalListScreen(
    rentals: List<RentalDto>,
    onSearch: (String) -> Unit,
    onCreateClick: () -> Unit,
    onReturnRental: (RentalDto, condition: String) -> Unit,
    onBack: () -> Unit
) {

}