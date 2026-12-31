package viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.model.EquipmentUnitDto
import data.model.RentalDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import repository.KameraKuRepository

class RentalViewModel(private val repo: KameraKuRepository) : ViewModel() {
    private val _rentals = MutableStateFlow<List<RentalDto>>(emptyList())
    val rentals: StateFlow<List<RentalDto>> = _rentals

    private val _availableUnits = MutableStateFlow<List<EquipmentUnitDto>>(emptyList())
    val availableUnits: StateFlow<List<EquipmentUnitDto>> = _availableUnits

    private val _feedback = MutableStateFlow<String?>(null)
    val feedback: StateFlow<String?> = _feedback

    fun loadRentals(search: String? = null) {
        viewModelScope.launch {
            repo.getRentals(search = search)
                .onSuccess { _rentals.value = it }
                .onFailure { _feedback.value = it.message }
        }
    }

    fun loadAvailableUnits() {
        viewModelScope.launch {
            repo.getUnits(status = "AVAILABLE")
                .onSuccess { _availableUnits.value = it }
        }
    }