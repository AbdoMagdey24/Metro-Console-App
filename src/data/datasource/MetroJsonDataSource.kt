package data.datasource

import com.google.gson.Gson
import data.model.MetroDTO
import java.io.File

class MetroJsonDataSource(
    private val path: String
) : MetroDataSource {

    private val gson = Gson()

    private val dto by lazy {

        gson.fromJson(
            File(path).readText(),
            MetroDTO::class.java
        )
    }

    override fun loadStations() =
        dto.stations

    override fun getTravelTime() =
        dto.travel_time_between_stations_minutes

}
