package com.health.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.health.model.Food;

@Service
public class FoodService {

    private List<Food> foodList = new ArrayList<>();
    public FoodService() {
        loadCSV();
    }

    private void loadCSV() {
        try {
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            getClass().getResourceAsStream("/food_data.csv")
                    )
            );

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Food food = new Food(
                        data[0],
                        Double.parseDouble(data[1]),
                        Double.parseDouble(data[2]),
                        Double.parseDouble(data[3]),
                        Double.parseDouble(data[4]),
                        Double.parseDouble(data[6])
                );

                foodList.add(food);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Food findFoodByName(String name) {
        return foodList.stream()
                .filter(f -> f.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
    
    public List<Food> getAllFoods() {
        return foodList;
    }
    public List<Food> searchFood(String keyword) throws Exception {

    List<Food> allFoods = getAllFoods();
    List<Food> result = new ArrayList<>();

    for(Food food : allFoods){
        if(food.getName().toLowerCase().contains(keyword.toLowerCase())){
            result.add(food);
        }
    }

    return result;
}
public List<Food> getFoodsByCalories(double min, double max) {

    List<Food> result = new ArrayList<>();

    for(Food food : foodList) {

        if(food.getCalories() >= min &&
           food.getCalories() <= max) {

            result.add(food);
        }
    }

    return result;
    }
    public List<Food> getFoodsByProtein(double minProtein) {

    List<Food> result = new ArrayList<>();

    for(Food food : foodList) {
        if(food.getProtein() >= minProtein) {
            result.add(food);
        }
    }

    return result;
    }
    public List<Food> topProteinFoods(int limit) {

    return foodList.stream()
        .sorted((a,b) -> Double.compare(b.getProtein(), a.getProtein()))
        .limit(limit)
        .toList();
}
public List<Food> getLowCalorieFoods(double maxCalories) {

    List<Food> result = new ArrayList<>();

    for(Food food : foodList) {
        if(food.getCalories() <= maxCalories) {
            result.add(food);
        }
    }

    return result;
}

}