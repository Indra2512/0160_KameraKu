package viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.model.CreateUnitRequest
import data.model.EquipmentDto
import data.model.EquipmentRequest
import data.model.EquipmentUnitDto
import data.model.UpdateUnitRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import repository.KameraKuRepository

class EquipmentViewModel(private val repo: KameraKuRepository) : ViewModel() {
    private val _equipments = MutableStateFlow<List<EquipmentDto>>(emptyList())
    val equipments: StateFlow<List<EquipmentDto>> = _equipments

    private val _units = MutableStateFlow<List<EquipmentUnitDto>>(emptyList())
    val units: StateFlow<List<EquipmentUnitDto>> = _units

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _feedback = MutableStateFlow<String?>(null)
    val feedback: StateFlow<String?> = _feedback

    fun loadEquipments(search: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            repo.getEquipments(search)
                .onSuccess { _equipments.value = it }
                .onFailure { _feedback.value = it.message }
            _isLoading.value = false
        }
    }

    fun saveEquipment(id: Long?, name: String, category: String, brand: String, desc: String, onDone: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            val req = EquipmentRequest(name, category, brand.ifBlank { null }, desc.ifBlank { null })
            val res = if (id == null) repo.createEquipment(req) else repo.updateEquipment(id, req)
            res.onSuccess {
                _feedback.value = if (id == null) "Alat ditambahkan" else "Alat diperbarui"
                loadEquipments()
                onDone()
            }.onFailure { _feedback.value = it.message }
            _isLoading.value = false
        }
    }

    fun deleteEquipment(id: Long) {
        viewModelScope.launch {
            repo.deleteEquipment(id)
                .onSuccess {
                    _feedback.value = "Alat dihapus"
                    loadEquipments()
                }
                .onFailure { _feedback.value = it.message }
        }
    }

    fun loadUnits(status: String? = null, search: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            repo.getUnits(status, search)
                .onSuccess { _units.value = it }
                .onFailure { _feedback.value = it.message }
            _isLoading.value = false
        }
    }

    fun addUnit(equipmentId: Long, unitCode: String, status: String, note: String) {
        viewModelScope.launch {
            repo.createUnit(CreateUnitRequest(equipmentId, unitCode, status, note.ifBlank { null }))
                .onSuccess {
                    _feedback.value = "Unit ditambahkan"
                    loadUnits()
                }
                .onFailure { _feedback.value = it.message }
        }
    }

    fun updateUnit(unit: EquipmentUnitDto, status: String, note: String) {
        viewModelScope.launch {
            repo.updateUnit(unit.id, UpdateUnitRequest(unit.unitCode, status, note.ifBlank { null })
            )
                .onSuccess {
                    _feedback.value = "Status unit diperbarui"
                    loadUnits()
                }
                .onFailure { _feedback.value = it.message }
        }
    }

    fun clearFeedback() {
        _feedback.value = null
    }
}

