package com.health.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class WaterLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private double liters;
    private LocalDate date;

    public WaterLog(){}

    public WaterLog(Long userId,double liters,LocalDate date){
        this.userId = userId;
        this.liters = liters;
        this.date = date;
    }

    public Long getId(){ return id; }
    public Long getUserId(){ return userId; }
    public double getLiters(){ return liters; }
    public LocalDate getDate(){ return date; }

    public void setId(Long id){ this.id=id; }
    public void setUserId(Long userId){ this.userId=userId; }
    public void setLiters(double liters){ this.liters=liters; }
    public void setDate(LocalDate date){ this.date=date; }
}