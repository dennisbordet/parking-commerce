package com.dbordet.parking.domain

class GetCommerceAvailabilityUseCase(
    private val parkingRepository: ParkingRepository,
) {
    suspend fun execute(): ParkingAvailability {
        return parkingRepository.getAvailability(commerceParking())
    }
}
