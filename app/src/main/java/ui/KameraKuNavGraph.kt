package ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import data.model.EquipmentDto
import ui.screens.EquipmentFormScreen
import ui.screens.EquipmentListScreen
import ui.screens.LoginScreen
import ui.screens.RegisterScreen
import ui.screens.RentalFormScreen
import ui.screens.RentalListScreen
import ui.screens.UnitListScreen
import viewmodel.AuthViewModel
import viewmodel.EquipmentViewModel
import viewmodel.RentalViewModel

@Composable
fun KameraKuNavGraph(
    authViewModel: AuthViewModel,
    equipmentViewModel: EquipmentViewModel,
    rentalViewModel: RentalViewModel
) {
    val navController = rememberNavController()
    val authState by authViewModel.uiState.collectAsState()
    val equipments by equipmentViewModel.equipments.collectAsState()
    val units by equipmentViewModel.units.collectAsState()
    val rentals by rentalViewModel.rentals.collectAsState()
    val availableUnits by rentalViewModel.availableUnits.collectAsState()

    var editingEquipment by remember { mutableStateOf<EquipmentDto?>(null) }

    val startDestination = if (authState.isAuthenticated) "equipments" else "login"

    LaunchedEffect(authState.isAuthenticated) {
        if (authState.isAuthenticated) {
            equipmentViewModel.loadEquipments()
            navController.navigate("equipments") {
                popUpTo("login") { inclusive = true }
            }
        }
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable("login") {
            LoginScreen(
                isLoading = authState.isLoading,
                error = authState.error,
                onLogin = { email, pass -> authViewModel.login(email, pass) },
                onNavigateRegister = { navController.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                isLoading = authState.isLoading,
                message = authState.message,
                error = authState.error,
                onRegister = { name, email, pass -> authViewModel.register(name, email, pass) },
                onBackToLogin = { navController.popBackStack() }
            )
        }
        composable("equipments") {
            EquipmentListScreen(
                equipments = equipments,
                onSearch = { equipmentViewModel.loadEquipments(it) },
                onAddClick = {
                    editingEquipment = null
                    navController.navigate("equipment_form")
                },
                onEditClick = {
                    editingEquipment = it
                    navController.navigate("equipment_form")
                },
                onDeleteClick = { equipmentViewModel.deleteEquipment(it) },
                onGoUnits = {
                    equipmentViewModel.loadUnits()
                    navController.navigate("units")
                },
                onGoRentals = {
                    rentalViewModel.loadRentals()
                    navController.navigate("rentals")
                },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate("login") { popUpTo(0) { inclusive = true } }
                }
            )
        }
        composable("equipment_form") {
            EquipmentFormScreen(
                initial = editingEquipment,
                onSave = { name, cat, brand, desc ->
                    equipmentViewModel.saveEquipment(editingEquipment?.id, name, cat, brand, desc) {
                        navController.popBackStack()
                    }
                },
                onCancel = { navController.popBackStack() }
            )
        }
        composable("units") {
            UnitListScreen(
                equipments = equipments,
                units = units,
                onAddUnit = { eqId, code, status, note -> equipmentViewModel.addUnit(eqId, code, status, note) },
                onUpdateUnit = { unit, status, note -> equipmentViewModel.updateUnit(unit, status, note) },
                onBack = { navController.popBackStack() }
            )
        }
        composable("rentals") {
            RentalListScreen(
                rentals = rentals,
                onSearch = { rentalViewModel.loadRentals(it) },
                onCreateClick = {
                    rentalViewModel.loadAvailableUnits()
                    navController.navigate("rental_form")
                },
                onReturnRental = { rental, cond -> rentalViewModel.returnRental(rental, cond) },
                onBack = { navController.popBackStack() }
            )
        }
        composable("rental_form") {
            RentalFormScreen(
                availableUnits = availableUnits,
                onSubmit = { name, phone, start, end, notes, ids ->
                    rentalViewModel.createRental(name, phone, start, end, notes, ids) {
                        navController.popBackStack()
                    }
                },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}