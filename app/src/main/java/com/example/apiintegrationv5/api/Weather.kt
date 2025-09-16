package com.example.apiintegrationv5.api

// Denna data class representerar 'weather'-objektet från API-svaret.
// Den är nödvändig för att hantera väderbeskrivningar och ikoner.
data class Weather(
    // Ett unikt ID för väderförhållandet.
    val id: Int,
    // En kortare beskrivning av vädret, t.ex. "Clouds".
    val main: String,
    // En mer detaljerad beskrivning, t.ex. "scattered clouds".
    val description: String,
    // Ikonkod som används för att hämta rätt väderikon.
    val icon: String
)
