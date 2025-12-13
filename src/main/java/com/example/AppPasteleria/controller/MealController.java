package com.example.AppPasteleria.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.AppPasteleria.model.Meal;
import com.example.AppPasteleria.service.MealService;

@RestController
@RequestMapping("/api/json/v1/")
public class MealController {

    @Autowired
    private MealService mealService;

    @GetMapping("1/search.php") 
    public List<Meal> getMeals(@RequestParam(name = "s", required = false) String query) {
        return mealService.searchMeals(query);
    }

    @GetMapping("1/filter.php")
    public List<Meal> filterMeals(@RequestParam(name = "c") String category) {
        return mealService.getMealsByCategory(category);
    }
}