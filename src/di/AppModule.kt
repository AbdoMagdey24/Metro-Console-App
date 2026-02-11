package di

import data.datasource.MetroJsonDataSource
import data.repo.MetroRepositoryImpl
import domain.usecase.FindRouteUseCase
import domain.usecases.*
import presentation.ConsoleController

object AppModule {

    fun provideController(): ConsoleController {

        val dataSource =
            MetroJsonDataSource(
                "cairo_metro_structured.json"
            )

        val repository =
            MetroRepositoryImpl(
                dataSource
            )

        val fare = CalculateFareUseCase()
        val time = CalculateTimeUseCase(repository)
        val bfsUseCase = BFSUseCase()

        val findRoute =
            FindRouteUseCase(repository, fare, time, bfsUseCase)
        val getFirstStationUseCase = GetFirstStationUseCase(repository)
        val getLastStationUseCase = GetLastStationUseCase(repository)
        val direction = GetDirectionUseCase(getFirstStationUseCase, getLastStationUseCase)

        return ConsoleController(
            findRoute,
            direction
        )
    }
}
