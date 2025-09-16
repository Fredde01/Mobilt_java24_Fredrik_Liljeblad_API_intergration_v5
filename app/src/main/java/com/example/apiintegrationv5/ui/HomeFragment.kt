package com.example.apiintegrationv5.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.apiintegrationv5.R

// HomeFragment är den första skärmen som visas när appen startas.
class HomeFragment : Fragment(R.layout.fragment_home) {

    // Denna funktion kallas när fragmentets vy har skapats.
    // Här konfigurerar vi knapparna och navigeringslogiken.
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Hitta knappen i layouten med id:et 'btnGoWeather'.
        val btnGoWeather = view.findViewById<Button>(R.id.btnGoWeather)

        // Ställ in en klicklyssnare på knappen.
        btnGoWeather.setOnClickListener {
            // Använd NavController för att navigera från HomeFragment till WeatherFragment.
            findNavController().navigate(R.id.action_homeFragment_to_weatherFragment)
        }
    }
}
