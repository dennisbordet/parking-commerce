package com.dbordet.parking.ui

import com.dbordet.parking.domain.ParkingAvailability

sealed interface ParkingUiState {
    data object Loading : ParkingUiState
    data class Success(val availability: ParkingAvailability) : ParkingUiState
}
