package com.calyrsoft.ucbp1.features.clock

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val clockModule = module {
    single<ClockDataSource> { ClockDataSourceImpl() }
    single<ClockRepository> { ClockRepositoryImpl(get()) }
    viewModel { ClockViewModel(get()) }
}