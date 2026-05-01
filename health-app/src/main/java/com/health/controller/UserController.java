package com.health.controller;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.health.model.Food;
import com.health.model.MealLog;
import com.health.model.User;
import com.health.model.WaterLog;
import com.health.model.WeightLog;
import com.health.model.WorkoutLog;
import com.health.repository.MealLogRepository;
import com.health.repository.UserRepository;
import com.health.repository.WaterLogRepository;
import com.health.repository.WeightLogRepository;
import com.health.repository.WorkoutLogRepository;
import com.health.service.FoodService;
import com.health.service.HealthService;
import com.health.service.MealService;

@RestController
@RequestMapping("/user")
public class UserController {
    private final HealthService healthService;
    private final UserRepository userRepository;
    private final FoodService foodService;
    private final MealLogRepository mealLogRepository;
    private final MealService mealService;
    private final WeightLogRepository weightLogRepository;
    private final WaterLogRepository waterLogRepository;
    private final WorkoutLogRepository workoutLogRepository;

public UserController(UserRepository userRepository,
                      HealthService healthService,WaterLogRepository waterLogRepository,
                      FoodService foodService,
                      MealLogRepository mealLogRepository,
                      MealService mealService,WeightLogRepository weightLogRepository,WorkoutLogRepository workoutLogRepository) {
    this.userRepository = userRepository;
    this.waterLogRepository = waterLogRepository;
    this.healthService = healthService;
    this.foodService = foodService;
    this.workoutLogRepository = workoutLogRepository;
    this.mealService = mealService;
    this.mealLogRepository = mealLogRepository;
    this.weightLogRepository = weightLogRepository;
}

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }
    @GetMapping("/bmi/{id}")
public double getBMI(@PathVariable Long id) {
    User user = userRepository.findById(id).orElse(null);

    if (user == null) {
        throw new RuntimeException("User not found");
    }

    return healthService.calculateBMI(user.getWeight(), user.getHeight());
}
@GetMapping("/bmr/{id}")
public double getBMR(@PathVariable Long id) {
    User user = userRepository.findById(id).orElse(null);

    if (user == null) {
        throw new RuntimeException("User not found");
    }

    return healthService.calculateBMR(user);
}
@GetMapping("/calories/{id}/{activity}")
public double getCalories(@PathVariable Long id,
                          @PathVariable String activity) {

    User user = userRepository.findById(id).orElse(null);

    if (user == null) {
        throw new RuntimeException("User not found");
    }

    return healthService.calculateCalories(user, activity);
}
@GetMapping("/goal/{id}/{activity}/{goal}")
public double getGoalCalories(@PathVariable Long id,
                             @PathVariable String activity,
                             @PathVariable String goal) {

    User user = userRepository.findById(id).orElse(null);

    if (user == null) {
        throw new RuntimeException("User not found");
    }

    return healthService.calculateGoalCalories(user, activity, goal);
}
@GetMapping("/macros/{id}/{activity}/{goal}")
public String getMacros(@PathVariable Long id,
                        @PathVariable String activity,
                        @PathVariable String goal) {

    User user = userRepository.findById(id).orElse(null);

    if (user == null) {
        throw new RuntimeException("User not found");
    }

    return healthService.calculateMacros(user, activity, goal);
}
@GetMapping("/diet/{id}")
public Map<String,Object> getDiet(@PathVariable Long id) throws Exception {

    User user = userRepository.findById(id).orElse(null);

    if(user == null){
        throw new RuntimeException("User not found");
    }

  double calories = healthService.calculateCalories(user, "moderate");
    List<Food> foods = foodService.getAllFoods();

    Map<String,Object> plan = new HashMap<>();

    plan.put("Target Calories", calories);
    plan.put("Breakfast", foods.get(0).getName());
    plan.put("Lunch", foods.get(10).getName());
    plan.put("Dinner", foods.get(20).getName());

    return plan;
}
@GetMapping("/ai-diet/{id}")
public Map<String,Object> getAiDiet(@PathVariable Long id) {

    User user = userRepository.findById(id).orElse(null);

    if(user == null) {
        throw new RuntimeException("User not found");
    }

   double targetCalories = healthService.calculateCalories(user, "moderate");
    List<Food> foods = foodService.getLowCalorieFoods(250);

    Map<String,Object> plan = new HashMap<>();

    plan.put("Target Calories", targetCalories);
    plan.put("Breakfast", foods.get(0).getName());
    plan.put("Lunch", foods.get(5).getName());
    plan.put("Dinner", foods.get(10).getName());
    plan.put("Snack", foods.get(15).getName());

    return plan;
}
@PostMapping("/eat/{id}/{foodName}")
public String eatFood(@PathVariable Long id,
                      @PathVariable String foodName) {

    Food food = foodService.findFoodByName(foodName);

    if(food == null) return "Food not found";

    MealLog log = new MealLog(id, food.getName(), food.getCalories());
    mealLogRepository.save(log);

    return "Food added successfully";
}
@GetMapping("/progress/{id}")
public Map<String,Object> progress(@PathVariable Long id) {

    User user = userRepository.findById(id).orElse(null);

    double target = healthService.calculateCalories(user, "moderate");

    List<MealLog> logs = mealLogRepository.findByUserId(id);

    double consumed = 0;
    List<String> foods = new ArrayList<>();

    for(MealLog log : logs){
        consumed += log.getCalories();
        foods.add(log.getFoodName());
    }

    Map<String,Object> result = new HashMap<>();
    result.put("TargetCalories", target);
    result.put("ConsumedCalories", consumed);
    result.put("RemainingCalories", target - consumed);
    result.put("FoodsEaten", foods);

    return result;
}
@GetMapping("/dashboard/{userId}/{activity}/{goal}")
public Map<String,Object> getDashboard(
        @PathVariable Long userId,
        @PathVariable String activity,
        @PathVariable String goal) {

    User user = userRepository.findById(userId).orElse(null);

    if(user == null){
        throw new RuntimeException("User not found");
    }

    double bmi = healthService.calculateBMI(user.getWeight(), user.getHeight());

    double bmr = healthService.calculateBMR(user);

    double target =
        healthService.calculateGoalCalories(user, activity, goal);

    double consumed =
        mealService.getTotalCalories(userId);

    double remaining = target - consumed;

    Map<String,Object> map = new HashMap<>();

    map.put("name", user.getName());
    map.put("BMI", round(bmi));
    map.put("BMR", round(bmr));
    map.put("targetCalories", round(target));
    map.put("consumedCalories", round(consumed));
    map.put("remainingCalories", round(remaining));
    map.put("goal", goal);

    return map;
}

private double round(double value){
    return Math.round(value * 100.0) / 100.0;
}
@GetMapping("/predict/{id}/{activity}/{goal}/{days}")
public Map<String,Object> predictWeight(
        @PathVariable Long id,
        @PathVariable String activity,
        @PathVariable String goal,
        @PathVariable int days) {

    User user = userRepository.findById(id).orElse(null);

    if(user == null){
        throw new RuntimeException("User not found");
    }

    double currentWeight = user.getWeight();

    double targetCalories =
        healthService.calculateGoalCalories(user, activity, goal);

    double normalCalories =
        healthService.calculateCalories(user, activity);

    double diff = normalCalories - targetCalories;

    if(goal.equalsIgnoreCase("gain")) {
        diff = targetCalories - normalCalories;
    }

    double totalChangeKg = (diff * days) / 7700.0;

    double predictedWeight =
        goal.equalsIgnoreCase("loss")
        ? currentWeight - totalChangeKg
        : currentWeight + totalChangeKg;

    Map<String,Object> map = new HashMap<>();

    map.put("currentWeight", round(currentWeight));
    map.put("predictedWeight", round(predictedWeight));
    map.put("days", days);
    map.put("goal", goal);

    return map;
}
@PutMapping("/update/{id}")
public User updateUser(@PathVariable Long id,
                       @RequestBody User newUser) {

    User user = userRepository.findById(id).orElse(null);

    if(user == null){
        throw new RuntimeException("User not found");
    }

    user.setName(newUser.getName());
    user.setAge(newUser.getAge());
    user.setGender(newUser.getGender());
    user.setWeight(newUser.getWeight());
    user.setHeight(newUser.getHeight());

    return userRepository.save(user);
}
@PostMapping("/weight/{userId}/{weight}")
public String saveWeight(@PathVariable Long userId,
                         @PathVariable double weight) {

    WeightLog log =
        new WeightLog(userId, weight, LocalDate.now());

    weightLogRepository.save(log);

    return "Weight saved successfully";
}
@GetMapping("/weight-history/{userId}")
public List<WeightLog> getWeightHistory(
        @PathVariable Long userId) {

    return weightLogRepository.findByUserId(userId);
}
@GetMapping("/weight-progress/{userId}")
public Map<String,Object> getWeightProgress(
        @PathVariable Long userId) {

    List<WeightLog> logs =
        weightLogRepository.findByUserId(userId);

    if(logs.isEmpty()){
        throw new RuntimeException("No weight data");
    }

    double startWeight = logs.get(0).getWeight();
    double currentWeight =
        logs.get(logs.size()-1).getWeight();

    double change = startWeight - currentWeight;

    double percent =
        (change / startWeight) * 100;

    Map<String,Object> map =
        new HashMap<>();

    map.put("startWeight", round(startWeight));
    map.put("currentWeight", round(currentWeight));
    map.put("weightLost", round(change));
    map.put("progressPercent", round(percent));

    return map;
}
@PostMapping("/water/{userId}/{liters}")
public String saveWater(
        @PathVariable Long userId,
        @PathVariable double liters) {

    WaterLog log =
        new WaterLog(userId, liters, LocalDate.now());

    waterLogRepository.save(log);

    return "Water saved successfully";
}
@GetMapping("/water-progress/{userId}")
public Map<String,Object> getWaterProgress(
        @PathVariable Long userId) {

    List<WaterLog> logs =
        waterLogRepository.findByUserId(userId);

    double total = 0;

    for(WaterLog log : logs){
        if(log.getDate().equals(LocalDate.now())){
            total += log.getLiters();
        }
    }

    double target = 3.0;

    Map<String,Object> map =
        new HashMap<>();

    map.put("todayWaterLiters", round(total));
    map.put("targetLiters", target);
    map.put("remainingLiters", round(target-total));

    return map;
}
@PostMapping("/workout/{userId}/{name}/{minutes}")
public String saveWorkout(
        @PathVariable Long userId,
        @PathVariable String name,
        @PathVariable int minutes) {

    double calories = 0;

    if(name.equalsIgnoreCase("walking"))
        calories = minutes * 4;

    else if(name.equalsIgnoreCase("running"))
        calories = minutes * 10;

    else if(name.equalsIgnoreCase("cycling"))
        calories = minutes * 8;

    else if(name.equalsIgnoreCase("gym"))
        calories = minutes * 7;

    else
        calories = minutes * 5;

    WorkoutLog log =
        new WorkoutLog(userId,name,minutes,
                       calories,LocalDate.now());

    workoutLogRepository.save(log);

    return "Workout saved successfully";
}
@GetMapping("/workout-progress/{userId}")
public Map<String,Object> getWorkoutProgress(
        @PathVariable Long userId) {

    List<WorkoutLog> logs =
        workoutLogRepository.findByUserId(userId);

    double burned = 0;
    int totalMinutes = 0;

    for(WorkoutLog log : logs){
        if(log.getDate().equals(LocalDate.now())){
            burned += log.getCaloriesBurned();
            totalMinutes += log.getMinutes();
        }
    }

    Map<String,Object> map =
        new HashMap<>();

    map.put("todayWorkoutMinutes", totalMinutes);
    map.put("todayCaloriesBurned", round(burned));

    return map;
}
}