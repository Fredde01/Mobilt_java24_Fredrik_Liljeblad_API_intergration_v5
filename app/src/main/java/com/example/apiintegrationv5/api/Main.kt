package com.example.apiintegrationv5.api

data class Main(
    val temp: Double,          // aktuell temperatur
    val feels_like: Double,    // upplevd temperatur
    val temp_min: Double,      // min temperatur
    val temp_max: Double,      // max temperatur
    val pressure: Int,         // lufttryck
    val humidity: Int          // luftfuktighet
)
