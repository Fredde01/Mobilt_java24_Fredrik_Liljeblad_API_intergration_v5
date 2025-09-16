Rapport: API-integration i väderappen
Denna app är en väderapplikation som integrerar med OpenWeatherMap API för att ge användaren tillgång till realtidsväder och en prognos. 
Hela appen är byggd med en tydlig struktur för att säkerställa att anrop och datahantering sker effektivt.

Användning av API:er och endpoints
Applikationen kommunicerar med två specifika endpoints från OpenWeatherMap API.

/weather: Denna endpoint används för att hämta aktuella väderförhållanden. 
Anropet tar emot stadens namn som parameter (q) och returnerar den senaste informationen, inklusive temperatur, väderbeskrivning och vindhastighet.

/forecast: Denna endpoint används för att hämta en 5-dagars prognos. 
Appen skickar en förfrågan för en specifik stad, och svaret innehåller väderdata i 3-timmarsintervall, som sedan applikationen bearbetar för att visa en daglig översikt.

Datahantering och appstruktur
För att hantera API-anropen används biblioteken Retrofit och Gson. 
Retrofit ansvarar för att skicka förfrågningarna och ta emot svaren, medan Gson automatiskt konverterar den inkommande JSON-datan till fördefinierade Kotlin data classes. 
Exempelvis matchar WeatherResponse.kt exakt strukturen från /weather-endpointen, vilket gör det enkelt att komma åt data som response.main.temp.

Applikationen är byggd med en fragmentbaserad arkitektur. Detta ger en tydlig separation av gränssnitt från logik. 
API-anropen utförs asynkront med Kotlin Coroutines och lifecycleScope för att undvika att blockera appens huvudtråd. Denna separation gör appen robust och ger en responsiv användarupplevelse.
