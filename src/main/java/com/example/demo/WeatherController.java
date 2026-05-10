package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

@Controller
public class WeatherController {

    @Value("${weather.api.key}")
    private String apiKey;

    // This handles the main page (http://localhost:8080/)
    @GetMapping("/")
    public String showHomePage() {
        return "index"; 
    }

    // This handles the "Check Weather" button click
    @GetMapping("/weather")
    public String getCityWeather(@RequestParam String city, Model model) {
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric";
        
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
            
            // Sending the data to the "index.html" page
            model.addAttribute("cityName", response.name);
            model.addAttribute("temp", response.main.temp);
            model.addAttribute("humidity", response.main.humidity);
            
        } catch (Exception e) {
            // Sending an error message if the city isn't found
            model.addAttribute("error", "City not found! Please check the spelling.");
        }
        
        return "index"; // This tells Java to stay on the index.html page to show results
    }
}