package com.dbordet.parking.domain

import java.time.Instant

data class ParkingAvailability(
    val address: String,
    val totalPlaces: Int,
    val availablePlaces: Int,
    val updatedAt: Instant,
) {
    val availabilityRatio: Float
        get() = if (totalPlaces == 0) 0f else availablePlaces.toFloat() / totalPlaces
}
