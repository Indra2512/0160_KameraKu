package ui

import androidx.compose.runtime.Composable
import viewmodel.AuthViewModel
import viewmodel.EquipmentViewModel
import viewmodel.RentalViewModel

@Composable
fun KameraKuNavGraph(
    authViewModel: AuthViewModel,
    equipmentViewModel: EquipmentViewModel,
    rentalViewModel: RentalViewModel
)