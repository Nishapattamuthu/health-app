package com.health.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class WeightLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private double weight;
    private LocalDate date;

    public WeightLog(){}

    public WeightLog(Long userId, double weight, LocalDate date){
        this.userId = userId;
        this.weight = weight;
        this.date = date;
    }

    public Long getId(){ return id; }
    public Long getUserId(){ return userId; }
    public double getWeight(){ return weight; }
    public LocalDate getDate(){ return date; }

    public void setId(Long id){ this.id = id; }
    public void setUserId(Long userId){ this.userId = userId; }
    public void setWeight(double weight){ this.weight = weight; }
    public void setDate(LocalDate date){ this.date = date; }
}