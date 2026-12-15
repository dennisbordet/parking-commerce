package com.dbordet.parking.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ParkingRecordsDTO(
    val results: List<ParkingDTO>,
)

@Serializable
data class ParkingDTO(
    @SerialName("adresse") val address: String,
    @SerialName("grp_exploitation") val totalPlaces: Int,
    @SerialName("grp_disponible") val availablePlaces: Int,
    @SerialName("grp_horodatage") val updatedAt: String,
)
