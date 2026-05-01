package com.health.service;

import org.springframework.stereotype.Service;

import com.health.model.User;

@Service
public class HealthService {

    public double calculateBMI(double weight, double heightCm) {
        double h = heightCm / 100;
        return weight / (h * h);
    }

    public double calculateBMR(User user) {
        if(user.getGender().equals("MALE")) {
            return 10 * user.getWeight() + 6.25 * user.getHeight()
                   - 5 * user.getAge() + 5;
        } else {
            return 10 * user.getWeight() + 6.25 * user.getHeight()
                   - 5 * user.getAge() - 161;
        }
    }
    public double calculateCalories(User user, String activityLevel) {
    double bmr = calculateBMR(user);

    switch (activityLevel.toUpperCase()) {
        case "SEDENTARY": return bmr * 1.2;
        case "LIGHT": return bmr * 1.375;
        case "MODERATE": return bmr * 1.55;
        case "ACTIVE": return bmr * 1.725;
        case "VERY_ACTIVE": return bmr * 1.9;
        default: return bmr;
    }
    }
    public double calculateGoalCalories(User user, String activity, String goal) {
    double calories = calculateCalories(user, activity);

    switch (goal.toUpperCase()) {
        case "LOSS":
            return calories - 500;
        case "GAIN":
            return calories + 500;
        case "MAINTAIN":
            return calories;
        default:
            return calories;
    }
    }
   public String calculateMacros(User user, String activity, String goal) {

    double calories = calculateGoalCalories(user, activity, goal);

    double protein = (calories * 0.30) / 4;
    double carbs = (calories * 0.40) / 4;
    double fat = (calories * 0.30) / 9;

    // ROUND to 2 decimal places
    calories = Math.round(calories * 100.0) / 100.0;
    protein = Math.round(protein * 100.0) / 100.0;
    carbs = Math.round(carbs * 100.0) / 100.0;
    fat = Math.round(fat * 100.0) / 100.0;

    return "Calories: " + calories +
           ", Protein: " + protein + "g" +
           ", Carbs: " + carbs + "g" +
           ", Fat: " + fat + "g";
}
}