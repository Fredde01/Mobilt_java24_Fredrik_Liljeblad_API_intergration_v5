package com.example.apiintegrationv5.api

//Denna data class är en datamodell som används för att representera en enskild dags väderprognos.
data class DailyForecast(
    // En sträng för att lagra namnet på dagen (t.ex. "Måndag").
    val day: String,
    // Ett decimaltal (Double) för att lagra temperaturen.
    val temp: Double,
    // En sträng för att lagra namnet på ikonen som representerar vädret.
    val icon: String
)
