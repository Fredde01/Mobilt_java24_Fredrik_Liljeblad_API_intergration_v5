package com.example.apiintegrationv5.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.apiintegrationv5.R
import com.example.apiintegrationv5.api.DailyForecast
import com.example.apiintegrationv5.api.RetrofitInstance
import com.example.apiintegrationv5.api.WeatherApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*

// Fragment som visar en 7-dagars väderprognos i en RecyclerView.
class ForecastFragment : Fragment() {

    // Lateinit-variabler som kommer att initialiseras senare i livscykeln.
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ForecastAdapter

    // Denna funktion skapar och initialiserar vyn för fragmentet.
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_forecast, container, false)

        // Hitta RecyclerView i layouten och ställ in dess layout manager.
        recyclerView = view.findViewById(R.id.rvForecast)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Instansiera adaptern med en tom lista vid skapandet
        adapter = ForecastAdapter(emptyList())
        recyclerView.adapter = adapter

        // Starta hämtningen av prognosdata direkt när fragmentet skapas.
        fetchForecast()

        return view
    }

    // Denna funktion kallas när fragmentets vy har skapats.
    // Här konfigurerar vi verktygsfältet och navigeringslogiken.
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar: androidx.appcompat.widget.Toolbar = view.findViewById(R.id.forecastToolbar)
        toolbar.title = "Forecast"

        // Använd den nya menyn
        toolbar.inflateMenu(R.menu.forecast_menu)
        toolbar.setOnMenuItemClickListener { item ->
            when(item.itemId) {
                // Navigering tillbaka till weatherFragment via verktygsfältet.
                R.id.menu_weather -> {
                    findNavController().navigate(R.id.action_forecastFragment_to_weatherFragment)
                    true
                }
                else -> false
            }
        }
    }

    // Denna funktion hämtar väderprognosdata från API:et.
    private fun fetchForecast() {
        // startar en coroutine för att hantera API-anropet utan att blockera UI-tråden
        lifecycleScope.launch {
            val api = RetrofitInstance.retrofit.create(WeatherApi::class.java)
            try {
                // Gör API-anropet på en bakgrundstråd (IO)
                val response = withContext(Dispatchers.IO) {
                    api.getForecast(
                        city = "Malmö",
                        apiKey = "4f420408cf8ee053a62a7084c97e280e",
                        units = "metric"
                    )
                }

                // Skapar en formatter för att extrahera endast datumet (t.ex. "2025-09-11")
                val dayFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

                // Gruppera API-prognoserna efter dag (datumet)
                val dailyForecastsMap = response.list.groupBy {
                    dayFormatter.format(SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(it.dt_txt)!!)
                }

                // Plocka ut den första prognosen för varje unik dag i kartan.
                val uniqueDailyForecasts = dailyForecastsMap.values.mapNotNull { it.firstOrNull() }

                // Nu konverterar vi dessa unika prognoser till din DailyForecast-modell
                val dailyForecasts = uniqueDailyForecasts.take(7).map { item ->
                    DailyForecast(
                        day = SimpleDateFormat("EEE", Locale.getDefault()).format(
                            SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(item.dt_txt)!!
                        ),
                        temp = item.main.temp,
                        icon = item.weather[0].icon
                    )
                }

                // Uppdatera adaptern med den nya datan.
                adapter.updateData(dailyForecasts)

            } catch (e: IOException) {
                // Visar ett felmeddelande om nätverket inte fungerar.
                Toast.makeText(requireContext(), "Network error: ${e.message}", Toast.LENGTH_SHORT).show()
            } catch (e: HttpException) {
                // Visar ett felmeddelande om HTTP-anropet misslyckas.
                Toast.makeText(requireContext(), "HTTP error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
