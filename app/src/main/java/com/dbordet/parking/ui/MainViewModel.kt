package com.dbordet.parking.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dbordet.parking.domain.GetCommerceAvailabilityUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val getCommerceAvailabilityUseCase: GetCommerceAvailabilityUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow<ParkingUiState>(ParkingUiState.Loading)
    val state: StateFlow<ParkingUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _state.value = ParkingUiState.Success(getCommerceAvailabilityUseCase.execute())
        }
    }
}
