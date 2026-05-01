package com.health.model;

public class Food {

    private String name;
    private double calories;
    private double carbs;
    private double protein;
    private double fats;
    private double fibre;

    public Food(String name, double calories, double carbs,
                double protein, double fats, double fibre) {
        this.name = name;
        this.calories = calories;
        this.carbs = carbs;
        this.protein = protein;
        this.fats = fats;
        this.fibre = fibre;
    }

    public String getName() { return name; }
    public double getCalories() { return calories; }
    public double getCarbs() { return carbs; }
    public double getProtein() { return protein; }
    public double getFats() { return fats; }
    public double getFibre() { return fibre; }
}