package com.health.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.health.model.Meal;
import com.health.repository.MealRepository;

@Service
public class MealService {

    private final MealRepository mealRepository;

    public MealService(MealRepository mealRepository) {
        this.mealRepository = mealRepository;
    }

    public Meal saveMeal(Meal meal) {
        return mealRepository.save(meal);
    }

    public List<Meal> getMealsByUser(Long userId) {
        return mealRepository.findByUserId(userId);
    }
    public double getTotalCalories(Long userId) {

    List<Meal> meals = mealRepository.findByUserId(userId);

    double total = 0;

    for (Meal meal : meals) {
        total += meal.getCalories() * meal.getQuantity();
    }

    return total;
}
}