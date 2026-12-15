package com.dbordet.parking.data

import retrofit2.http.GET
import retrofit2.http.Query

interface ParkingService {

    @GET("records")
    suspend fun getParkings(@Query("where") where: String): ParkingRecordsDTO
}
