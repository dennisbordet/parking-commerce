package com.dbordet.parking

import com.dbordet.parking.data.ParkingRepositoryImpl
import com.dbordet.parking.domain.GetCommerceAvailabilityUseCase
import com.dbordet.parking.domain.ParkingRepository
import com.dbordet.parking.ui.MainViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule =
    module {
        viewModelOf(::MainViewModel)
        factory<ParkingRepository> { ParkingRepositoryImpl() }
        factoryOf(::GetCommerceAvailabilityUseCase)
    }
