package com.example.weather;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Random;

@RestController
public class WeatherController {

    private static final String[] EMOJIS = {
            "☀️ Sunny",
            "🌧️ Rainy",
            "⛅ Partly Cloudy",
            "🌩️ Thunderstorm",
            "❄️ Snowy",
            "🌫️ Foggy"
    };

    @GetMapping("/weather")
    public Map<String, String> getWeather() {
        Random random = new Random();
        String weather = EMOJIS[random.nextInt(EMOJIS.length)];
        return Map.of("weather", weather);
    }
}
