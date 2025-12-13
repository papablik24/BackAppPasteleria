package com.example.AppPasteleria.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.AppPasteleria.model.Meal;


@Repository
public interface MealRepository extends JpaRepository<Meal, String> {
    
    
    List<Meal> findByStrMealContainingIgnoreCase(String strMeal);

    
    List<Meal> findByStrCategory(String strCategory);
}