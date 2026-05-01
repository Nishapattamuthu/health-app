package com.health.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.health.model.Meal;
import com.health.model.User;
import com.health.repository.UserRepository;
import com.health.service.HealthService;
import com.health.service.MealService;

@RestController
@RequestMapping("/meal")
public class MealController {

    private final MealService mealService;
    private final UserRepository userRepository;
    private final HealthService healthService;

    public MealController(MealService mealService,
                          UserRepository userRepository,
                          HealthService healthService) {
        this.mealService = mealService;
        this.userRepository = userRepository;
        this.healthService = healthService;
    }

    @PostMapping("/add")
    public Meal addMeal(@RequestBody Meal meal) {
        return mealService.saveMeal(meal);
    }

    @GetMapping("/user/{userId}")
    public List<Meal> getUserMeals(@PathVariable Long userId) {
        return mealService.getMealsByUser(userId);
    }

    @GetMapping("/calories/{userId}")
    public double getCalories(@PathVariable Long userId) {
        return mealService.getTotalCalories(userId);
    }

    @GetMapping("/remaining/{userId}/{activity}/{goal}")
    public double getRemainingCalories(@PathVariable Long userId,
                                       @PathVariable String activity,
                                       @PathVariable String goal) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        double targetCalories =
                healthService.calculateGoalCalories(user, activity, goal);

        double consumed =
                mealService.getTotalCalories(userId);

        return targetCalories - consumed;
    }
}