package com.example.apiintegrationv5.api

// Denna data klass representerar 'wind'-objektet från API-svaret.
// Den är nödvändig för att hantera vindhastighet och riktning.
data class Wind(
    // Vindhastighet i meter per sekund.
    val speed: Double,
    // Vindriktning i grader (0-360).
    val deg: Int
)
