package com.health.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.health.model.User;
import com.health.repository.UserRepository;
import com.health.service.HealthService;
import com.health.service.MealService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final UserRepository userRepository;
    private final HealthService healthService;
    private final MealService mealService;

    public DashboardController(UserRepository userRepository,
                               HealthService healthService,
                               MealService mealService) {
        this.userRepository = userRepository;
        this.healthService = healthService;
        this.mealService = mealService;
    }

    @GetMapping("/{userId}/{activity}/{goal}")
    public Map<String, Object> getDashboard(@PathVariable Long userId,
                                            @PathVariable String activity,
                                            @PathVariable String goal) {

        User user = userRepository.findById(userId).orElse(null);

        if(user == null) {
            throw new RuntimeException("User not found");
        }

        double target =
            healthService.calculateGoalCalories(user, activity, goal);

        double consumed =
            mealService.getTotalCalories(userId);

        double remaining = target - consumed;

        int meals =
            mealService.getMealsByUser(userId).size();

        Map<String,Object> data = new HashMap<>();

        data.put("userId", userId);
        data.put("targetCalories", Math.round(target * 100.0) / 100.0);
        data.put("remainingCalories", Math.round(remaining * 100.0) / 100.0);
        data.put("consumedCalories", Math.round(consumed * 100.0) / 100.0);
        data.put("totalMeals", meals);

        return data;
    }
}