package com.example.AppPasteleria.service;

import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.AppPasteleria.model.Meal;
import com.example.AppPasteleria.model.MealResponse;

@Service
public class MealService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String BASE_URL = "https://www.themealdb.com/api/json/v1/1/";

   
    public List<Meal> searchMeals(String query) {
        String url = BASE_URL + "search.php?s=" + (query != null ? query : "");
        return fetchFromApi(url);
    }

    
    public List<Meal> getMealsByCategory(String category) {
        String url = BASE_URL + "filter.php?c=" + category;
        return fetchFromApi(url);
    }

   
    public List<Meal> getAllMeals() {
        return searchMeals(""); 
    }

    
    private List<Meal> fetchFromApi(String url) {
        try {
            MealResponse response = restTemplate.getForObject(url, MealResponse.class);
            if (response != null && response.getMeals() != null) {
                return response.getMeals();
            }
        } catch (Exception e) {
            e.printStackTrace(); 
        }
        return Collections.emptyList(); 
    }
}