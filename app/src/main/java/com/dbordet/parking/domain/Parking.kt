package com.dbordet.parking.domain

data class Parking(
    val name: String,
    val id: String,
)

fun commerceParking(): Parking {
    return Parking(
        name = "Commerce",
        id = "COMMERCE",
    )
}
