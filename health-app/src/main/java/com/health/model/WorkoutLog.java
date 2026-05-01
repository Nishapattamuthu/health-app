package com.health.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class WorkoutLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String workoutName;
    private int minutes;
    private double caloriesBurned;
    private LocalDate date;

    public WorkoutLog(){}

    public WorkoutLog(Long userId,String workoutName,
                      int minutes,double caloriesBurned,
                      LocalDate date){
        this.userId = userId;
        this.workoutName = workoutName;
        this.minutes = minutes;
        this.caloriesBurned = caloriesBurned;
        this.date = date;
    }

    public Long getId(){ return id; }
    public Long getUserId(){ return userId; }
    public String getWorkoutName(){ return workoutName; }
    public int getMinutes(){ return minutes; }
    public double getCaloriesBurned(){ return caloriesBurned; }
    public LocalDate getDate(){ return date; }

    public void setId(Long id){ this.id=id; }
    public void setUserId(Long userId){ this.userId=userId; }
    public void setWorkoutName(String workoutName){ this.workoutName=workoutName; }
    public void setMinutes(int minutes){ this.minutes=minutes; }
    public void setCaloriesBurned(double caloriesBurned){ this.caloriesBurned=caloriesBurned; }
    public void setDate(LocalDate date){ this.date=date; }
}