package com.example.apiintegrationv5.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.apiintegrationv5.R
import com.example.apiintegrationv5.api.RetrofitInstance
import com.example.apiintegrationv5.api.WeatherApi
import com.example.apiintegrationv5.api.WeatherResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

// Fragment för att söka efter väder i en specifik stad.
class SearchFragment : Fragment() {

    // Lateinit-variabler för UI-elementen.
    private lateinit var etCityName: EditText
    private lateinit var btnSearch: Button
    private lateinit var tvCityName: TextView
    private lateinit var tvTemperature: TextView
    private lateinit var tvDescription: TextView
    private lateinit var tvWindSpeed: TextView
    private lateinit var ivWeatherIcon: ImageView

    // Skapar och initialiserar fragmentets vy.
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_search, container, false)

        // Hämta referenser till alla UI-element
        etCityName = view.findViewById(R.id.etCityName)
        btnSearch = view.findViewById(R.id.btnSearch)
        tvCityName = view.findViewById(R.id.tvCityName)
        tvTemperature = view.findViewById(R.id.tvTemperature)
        tvDescription = view.findViewById(R.id.tvDescription)
        tvWindSpeed = view.findViewById(R.id.tvWindSpeed)
        ivWeatherIcon = view.findViewById(R.id.ivWeatherIcon)

        // Ställer in klicklyssnare för sökknappen.
        btnSearch.setOnClickListener {
            val cityName = etCityName.text.toString().trim()
            if (cityName.isNotBlank()) {
                fetchWeather(cityName)
            } else {
                Toast.makeText(requireContext(), "Enter a city name", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    // Denna funktion kallas när fragmentets vy har skapats.
    // Här konfigurerar vi verktygsfältet och navigeringslogiken.
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar: androidx.appcompat.widget.Toolbar = view.findViewById(R.id.searchToolbar)
        toolbar.title = "Search"

        // Använd den nya menyn.
        toolbar.inflateMenu(R.menu.search_menu)
        toolbar.setOnMenuItemClickListener { item ->
            when(item.itemId) {
                // Navigering tillbaka till väderfragmentet.
                R.id.menu_weather -> {
                    findNavController().navigate(R.id.action_searchFragment_to_weatherFragment)
                    true
                }
                // Navigering till startsidan.
                R.id.menu_home -> {
                    findNavController().navigate(R.id.action_searchFragment_to_homeFragment)
                    true
                }
                else -> false

            }
        }
    }

    // Denna funktion hämtar väderdata från API:et.
    private fun fetchWeather(cityName: String) {
        // startar en coroutine för att hantera API-anropet utan att blockera UI-tråden
        lifecycleScope.launch {
            val api = RetrofitInstance.retrofit.create(WeatherApi::class.java)
            try {
                // Gör API-anropet på en bakgrundstråd (IO).
                val response: WeatherResponse = withContext(Dispatchers.IO) {
                    api.getWeather(city = cityName, apiKey = "4f420408cf8ee053a62a7084c97e280e", units = "metric")
                }

                // Uppdatera UI med väderdata.
                tvCityName.text = cityName
                tvTemperature.text = "Temperature: ${response.main.temp}°C"
                tvDescription.text = "Weather: ${response.weather[0].description}"
                tvWindSpeed.text = "Wind: ${response.wind.speed} m/s"

                // Ladda väderikonen med Glide.
                val iconCode = response.weather[0].icon
                val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"
                Glide.with(requireContext()).load(iconUrl).into(ivWeatherIcon)

            } catch (e: IOException) {
                // Visar felmeddelande om nätverket inte fungerar.
                Toast.makeText(requireContext(), "Nätverksfel: Kontrollera din internetanslutning", Toast.LENGTH_SHORT).show()
            } catch (e: HttpException) {
                // Visar felmeddelande om staden inte kunde hittas.
                Toast.makeText(requireContext(), "HTTP-fel: Hittade inte staden", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
