package com.example.AppPasteleria.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class MealResponse {
    @JsonProperty("meals")
    private List<Meal> meals;

    public List<Meal> getMeals() {
        return meals;
    }
}