package data.datasource

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import data.model.StationDTO
import java.net.URL

class MetroApiDataSource(
    private val apiUrl: String = "https://el-menshawy-default-rtdb.firebaseio.com/stations_with_more_fields.json"
) : MetroDataSource {

    private val gson = Gson()

    // Fixed travel time between adjacent stations (minutes)
    private val travelTimeBetweenStations = 3

    private val stations: List<StationDTO> by lazy {
        val json = URL(apiUrl).readText()
        val type = object : TypeToken<List<StationDTO>>() {}.type
        gson.fromJson(json, type)
    }

    override fun loadStations(): List<StationDTO> = stations

    override fun getTravelTime(): Int = travelTimeBetweenStations
}

