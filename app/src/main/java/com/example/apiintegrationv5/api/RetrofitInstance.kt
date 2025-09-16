package com.example.apiintegrationv5.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// 'object' gör klassen till en singleton, vilket betyder att det bara kan finnas en instans
object RetrofitInstance {

    // "by lazy" ser till att Retrofit-klienten bara skapas en enda gång/när den behövs första gången
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            // .baseUrl anger den grundläggande webbadressen för alla API-anrop.
            // Resten av adressen läggs till av Retrofit baserat på 'WeatherApi' gränssnittet.
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            // .addConverterFactory berättar för Retrofit att den ska använda Gson
            // för att automatiskt omvandla JSON-svar till Kotlin-dataobjekt.

            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
