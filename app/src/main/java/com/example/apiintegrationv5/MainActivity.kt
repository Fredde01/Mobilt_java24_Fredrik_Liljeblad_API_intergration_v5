package com.example.apiintegrationv5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

// MainActivity fungerar som appens huvudsakliga startpunkt.
// Den ärver från AppCompatActivity för att säkerställa kompatibilitet med äldre Android-versioner.
class MainActivity : AppCompatActivity() {

    // onCreate är den första metoden som kallas när Activityn skapas.
    override fun onCreate(savedInstanceState: Bundle?) {
        // super.onCreate() måste alltid kallas för att initialisera basklassen.
        super.onCreate(savedInstanceState)

        // Denna rad länkar din Kotlin-kod till layoutfilen (XML).
        // Appen vet därmed vilken vy (layout) den ska visa på skärmen.
        setContentView(R.layout.activity_main)
    }
}
