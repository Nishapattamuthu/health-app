package com.health.model;

import jakarta.persistence.*;

@Entity
public class MealLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String foodName;
    private double calories;

    public MealLog() {}

    public MealLog(Long userId, String foodName, double calories) {
        this.userId = userId;
        this.foodName = foodName;
        this.calories = calories;
    }

    public Long getUserId() { return userId; }
    public String getFoodName() { return foodName; }
    public double getCalories() { return calories; }
}