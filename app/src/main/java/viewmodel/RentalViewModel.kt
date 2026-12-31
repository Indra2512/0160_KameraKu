package viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.model.CreateRentalRequest
import data.model.EquipmentUnitDto
import data.model.RentalDto
import data.model.ReturnItemRequest
import data.model.ReturnRentalRequest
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

    fun createRental(
        customerName: String,
        customerPhone: String,
        startDate: String,
        endDate: String,
        notes: String,
        unitIds: List<Long>,
        onDone: () -> Unit
    ) {
        viewModelScope.launch {
            repo.createRental(
                CreateRentalRequest(
                    customerName = customerName,
                    customerPhone = customerPhone.ifBlank { null },
                    startDate = startDate,
                    endDate = endDate,
                    notes = notes.ifBlank { null },
                    unitIds = unitIds
                )
            ).onSuccess {
                _feedback.value = "Penyewaan berhasil dicatat"
                loadRentals()
                onDone()
            }.onFailure {
                _feedback.value = it.message // termasuk pesan 409 anti-double-booking
            }
        }
    }

    fun returnRental(rental: RentalDto, returnCondition: String = "GOOD", returnNote: String = "") {
        viewModelScope.launch {
            val items = rental.items.map {
                ReturnItemRequest(
                    unitId = it.unitId,
                    returnCondition = returnCondition,
                    returnNote = returnNote.ifBlank { null }
                )
            }
            repo.returnRental(rental.id, ReturnRentalRequest(items = items))
                .onSuccess {
                    _feedback.value = "Pengembalian diproses"
                    loadRentals()
                }
                .onFailure { _feedback.value = it.message }
        }
    }

    fun clearFeedback() {
        _feedback.value = null
    }
}