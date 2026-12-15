package com.dbordet.parking.data

import com.dbordet.parking.domain.Parking
import com.dbordet.parking.domain.ParkingAvailability
import com.dbordet.parking.domain.ParkingRepository
import java.time.Instant

class ParkingRepositoryImpl : ParkingRepository {
    override suspend fun getAvailability(parking: Parking): ParkingAvailability {
        return ParkingAvailability(
            address = "Place du Commerce",
            totalPlaces = 406,
            availablePlaces = 206,
            updatedAt = Instant.now(),
        )
    }
}
