package com.example.AppPasteleria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "meal")
public class Meal {
    
    @Id
    
    private String idMeal;
    
    private String strMeal;
    private String strMealThumb;
    
    
    private String strCategory; 
}
