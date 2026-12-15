package com.dbordet.parking.domain

interface ParkingRepository {
    suspend fun getAvailability(parking: Parking): ParkingAvailability
}
