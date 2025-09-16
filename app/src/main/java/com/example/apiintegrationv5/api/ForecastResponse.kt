package com.example.apiintegrationv5.api

// Denna data class matchar huvudobjektet i API-svaret för prognoser.
// Den innehåller en lista av 'ForecastItem' som representerar varje prognos.
data class ForecastResponse(
    val list: List<ForecastItem>
)

// Denna data class representerar en enskild prognos från listan.
// Den återanvänder de befintliga dataklasserna för 'Main' och 'Weather'
data class ForecastItem(
    val dt_txt: String,
    // Återanvänder den befintliga 'Main'-klassen för temperaturdata.
    val main: Main,
    // Återanvänder den befintliga 'Weather'-klassen för väderbeskrivning.
    val weather: List<Weather>
)

