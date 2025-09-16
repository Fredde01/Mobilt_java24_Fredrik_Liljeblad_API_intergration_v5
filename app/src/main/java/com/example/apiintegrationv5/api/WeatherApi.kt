package com.example.apiintegrationv5.api

import retrofit2.http.GET
import retrofit2.http.Query

// Detta interface definierar API-anrop som din app kan göra.
// Retrofit använder denna information för att bygga och skicka HTTP-förfrågningar.
interface WeatherApi {

    // @GET specificerar att detta är ett GET-anrop och slutet på URL:en för aktuellt väder.
    // "suspend" gör att anropet körs i bakgrunden utan att blockera appens huvudtråd.
    @GET("weather")
    suspend fun getWeather(
        // @Query lägger till parametrar till URL:en, t.ex. "?q=Malmö".
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String
    ): WeatherResponse

    // En likadan funktion för att hämta väderprognos (forecast).
    @GET("forecast")
    suspend fun getForecast(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String
    ): ForecastResponse

}
