package com.example.rterter;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.time.LocalDateTime;

@MappedSuperclass
public class AbstractComputer {
    @Id
    @GeneratedValue
    int id;
    boolean isFree;
    double priceToMinute;
    java.time.LocalDateTime busyUntil;

    public AbstractComputer() {};

    public AbstractComputer(double priceToMinute) {
        this.isFree = true;
        this.priceToMinute = priceToMinute;
    }

    public LocalDateTime getBusyUntil() {
        return busyUntil;
    }

    public void setBusyUntil(LocalDateTime busyUntil) {
        this.busyUntil = busyUntil;
    }

    public void setPriceToMinute(double priceToMinute) {
        this.priceToMinute = priceToMinute;
    }

    public int getId() {
        return id;
    }

    public boolean isFree() {
        return isFree;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFree(boolean free) {
        isFree = free;
    }

    public void setPriceToUse(double priceToUse) {
        this.priceToMinute = priceToUse;
    }

    public double getPriceToMinute() {
        return priceToMinute;
    }
}
