package viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.model.EquipmentDto
import data.model.EquipmentRequest
import data.model.EquipmentUnitDto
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

