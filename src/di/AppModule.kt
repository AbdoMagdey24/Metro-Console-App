package di

import data.datasource.MetroApiDataSource
import data.repo.MetroRepositoryImpl
import domain.usecases.*
import presentation.ConsoleController

object AppModule {

    fun provideController(): ConsoleController {

        val dataSource = MetroApiDataSource()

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
