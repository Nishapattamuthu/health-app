package com.health.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.health.model.Food;
import com.health.service.FoodService;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    // Get all foods
    @GetMapping("/all")
    public List<Food> getAllFoods() {
        return foodService.getAllFoods();
    }

    // Get food by name
    @GetMapping("/name/{name}")
    public Food getFood(@PathVariable String name) {
        return foodService.findFoodByName(name);
    }
    @GetMapping("/search/{name}")
    public List<Food> searchFood(@PathVariable String name) throws Exception {
    return foodService.searchFood(name);
    }
  @GetMapping("/calories/{min}/{max}")
    public List<Food> getFoodsByCalories(@PathVariable double min,
                                         @PathVariable double max) {
        return foodService.getFoodsByCalories(min, max);
    }
   @GetMapping("/protein/{min}")
    public List<Food> getFoodsByProtein(@PathVariable double min) {
        return foodService.getFoodsByProtein(min);
    }
    @GetMapping("/top-protein/{limit}")
public List<Food> topProteinFoods(@PathVariable int limit) {
    return foodService.topProteinFoods(limit);
}
}