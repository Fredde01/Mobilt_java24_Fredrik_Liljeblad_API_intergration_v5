package com.example.apiintegrationv5.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apiintegrationv5.R
import com.example.apiintegrationv5.api.DailyForecast

// Denna klass fungerar som en adapter för vår RecyclerView.
// Den anpassar DailyForecast-datamodellen till de visuella listobjekten på skärmen.
class ForecastAdapter(private var forecasts: List<DailyForecast>) :
    RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder>() {

    // Denna inre klass representerar varje enskilt listobjekt.
    // Den håller referenser till vyerna (TextViews och ImageView) för att undvika
    // att söka efter dem igen, vilket förbättrar prestandan.
    class ForecastViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val date: TextView = view.findViewById(R.id.tvDay)
        val temp: TextView = view.findViewById(R.id.tvTemp)
        val icon: ImageView = view.findViewById(R.id.ivForecastIcon)
    }

    // Denna funktion kallas när RecyclerView behöver en ny rad (ViewHolder).
    // Den "blåser upp" (inflaterar) layoutfilen item_forecast.xml
    // för att skapa ett nytt listobjekt.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ForecastViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_forecast, parent, false)
        return ForecastViewHolder(view)
    }

    // Denna funktion binder data till ett befintligt listobjekt (ViewHolder).
    // Den tar den specifika prognosdata från listan baserat på dess position
    // och fyller i all information, som datum, temperatur och ikon.
    override fun onBindViewHolder(holder: ForecastViewHolder, position: Int) {
        val dailyForecast = forecasts[position]
        holder.date.text = dailyForecast.day
        holder.temp.text = "${dailyForecast.temp}°C"

        // Använder Glide-biblioteket för att asynkront ladda väderikonen från en URL.
        val iconUrl = "https://openweathermap.org/img/wn/${dailyForecast.icon}@2x.png"
        Glide.with(holder.icon.context)
            .load(iconUrl)
            .into(holder.icon)
    }

    // Returnerar det totala antalet objekt i datamängden.
    // Denna funktion är nödvändig för att RecyclerView ska veta hur många rader den ska visa.
    override fun getItemCount() = forecasts.size

    // En publik metod för att uppdatera adapterns data.
    // Det är god praxis att ha en separat metod för att uppdatera data.
    // notifyDataSetChanged() meddelar adaptern att datan har ändrats
    // så att den kan uppdatera vyerna.
    fun updateData(newForecasts: List<DailyForecast>) {
        forecasts = newForecasts
        notifyDataSetChanged()
    }
}
