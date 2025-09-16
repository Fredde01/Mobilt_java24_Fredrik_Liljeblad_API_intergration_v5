package com.example.apiintegrationv5.api

// Denna data class representerar 'sys'-objektet i API-svaret.
// Den är nödvändig för att korrekt hantera och lagra data som
// landskod, soluppgång och solnedgång.
data class Sys(
    // landskod, t.ex. "SE"
    val country: String,
    // soluppgångstid i Unix-format (sekunder sedan 1970-01-01)
    val sunrise: Long,
    // solnedgångstid i Unix-format (sekunder sedan 1970-01-01)
    val sunset: Long
)
