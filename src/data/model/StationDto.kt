package data.model

data class StationDTO(

    val id: Int,

    val name: String,

    val line: String,

    val line_id: Int?,

    val station_number: Int?,

    val order: Int,

    val is_transfer: Boolean,

    val transfer_lines: List<String>?,

    val transfer_station_ids: List<Int>?,

    val next_station_id: Int?,

    val previous_station_id: Int?,

    val travel_time_from_start_minutes: Int?
)
