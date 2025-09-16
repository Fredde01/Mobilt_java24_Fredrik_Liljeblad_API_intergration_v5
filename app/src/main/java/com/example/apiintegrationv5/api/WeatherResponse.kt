package com.example.apiintegrationv5.api

// Denna data class fungerar som en huvudmodell för hela API-svaret för aktuellt väder.
// Den är avgörande för att Retrofit och Gson automatiskt ska kunna konvertera JSON-datan
// till ett lättanvänt Kotlin-objekt.
data class WeatherResponse(
    // 'weather' är en lista med väderbeskrivningar (kan innehålla flera).
    val weather: List<Weather>,
    // 'main' innehåller huvuddata som temperatur och tryck.
    val main: Main,
    // 'wind' innehåller data om vindhastighet och riktning.
    val wind: Wind,
    // 'sys' innehåller systemdata som landskod och tider för soluppgång/solnedgång.
    val sys: Sys,
    // 'name' är namnet på staden.
    val name: String
)
