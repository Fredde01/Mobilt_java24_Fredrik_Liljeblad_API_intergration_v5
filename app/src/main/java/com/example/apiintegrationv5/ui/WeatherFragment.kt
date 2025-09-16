package com.example.apiintegrationv5.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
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
import androidx.navigation.fragment.findNavController

// Fragment som visar det aktuella vädret för en stad.
class WeatherFragment : Fragment() {

    // Lateinit-variabler för UI-elementen som ska initialiseras senare.
    private lateinit var ivWeatherIcon: ImageView
    private lateinit var tvTemperature: TextView
    private lateinit var tvDescription: TextView
    private lateinit var tvWindSpeed: TextView
    private lateinit var tvCityName: TextView

    // Ett "companion object" med en statisk funktion för att skapa en ny instans av fragmentet
    // och skicka med data via ett Bundle. Detta är ett alternativ till Safe Args.
    companion object {
        private const val CITY_NAME_KEY = "city_name"

        fun newInstance(cityName: String): WeatherFragment {
            val fragment = WeatherFragment()
            val args = Bundle()
            args.putString(CITY_NAME_KEY, cityName)
            fragment.arguments = args
            return fragment
        }
    }

    // Denna funktion skapar och initialiserar fragmentets vy.
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_weather, container, false)

        // Hämta referenser till alla UI-element.
        ivWeatherIcon = view.findViewById(R.id.ivWeatherIcon)
        tvTemperature = view.findViewById(R.id.tvTemperature)
        tvDescription = view.findViewById(R.id.tvDescription)
        tvWindSpeed = view.findViewById(R.id.tvWindSpeed)
        tvCityName = view.findViewById(R.id.tvCity)

        // Hämta stadsnamnet från argumenten, eller använd "Malmö" som standard.
        // Detta är den kod som hanterar datan som skickas med i "newInstance".
        val cityName = arguments?.getString(CITY_NAME_KEY) ?: "Malmö"

        // Starta hämtningen av väderdata.
        fetchWeather(cityName)

        return view
    }

    // Denna funktion kallas när fragmentets vy har skapats.
    // Här konfigurerar vi verktygsfältet och navigeringslogiken.
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar: androidx.appcompat.widget.Toolbar = view.findViewById(R.id.weatherToolbar)
        toolbar.title = "Weather"

        // Skapar menyn i verktygsfältet från resursfilen.
        toolbar.inflateMenu(R.menu.weather_menu)

        // Sätter en klicklyssnare för menyalternativen.
        toolbar.setOnMenuItemClickListener { item ->
            when(item.itemId) {
                // Navigering till startsidan.
                R.id.menu_home -> {
                    findNavController().navigate(R.id.action_weatherFragment_to_homeFragment)
                    true
                }
                // Navigering till prognosfragmentet.
                R.id.menu_forecast -> {
                    findNavController().navigate(R.id.action_weatherFragment_to_forecastFragment)
                    true
                }
                // Navigering till sökfragmentet.
                R.id.menu_search -> {
                    findNavController().navigate(R.id.action_weatherFragment_to_searchFragment)
                    true
                }
                else -> false
            }
        }
    }


    // Denna funktion hämtar väderdata från API:et.
    private fun fetchWeather(cityName: String) {
        // Startar en coroutine för att hantera API-anropet utan att blockera UI-tråden.
        lifecycleScope.launch {
            val api = RetrofitInstance.retrofit.create(WeatherApi::class.java)
            try {
                // Gör API-anropet på en bakgrundstråd (Dispatchers.IO).
                val response: WeatherResponse = withContext(Dispatchers.IO) {
                    api.getWeather(city = cityName, apiKey = "4f420408cf8ee053a62a7084c97e280e", units = "metric")
                }

                // Uppdatera UI med den hämtade väderdatan.
                tvCityName.text = cityName
                tvTemperature.text = "Temperature: ${response.main.temp}°C"
                tvDescription.text = "Weather: ${response.weather[0].description}"
                tvWindSpeed.text = "Wind: ${response.wind.speed} m/s"

                // Ladda väderikonen med biblioteket Glide.
                val iconCode = response.weather[0].icon
                val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"
                Glide.with(requireContext()).load(iconUrl).into(ivWeatherIcon)

            } catch (e: IOException) {
                // Hanterar nätverksfel.
                Toast.makeText(requireContext(), "Network error: ${e.message}", Toast.LENGTH_SHORT).show()
            } catch (e: HttpException) {
                // Hanterar HTTP-fel, till exempel om staden inte hittades.
                Toast.makeText(requireContext(), "HTTP error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
