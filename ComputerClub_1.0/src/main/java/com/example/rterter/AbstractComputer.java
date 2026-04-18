package com.example.rterter;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class AbstractComputer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    boolean isFree;
    double priceToMinute;
    java.time.LocalDateTime busyUntil;
    boolean DefaultNeedPay;
    boolean PremNeedPay;
    boolean PremCanPlay;
    boolean DefaultCanPlay;

    public AbstractComputer() {};

    public AbstractComputer(double priceToMinute, boolean DefaultNeedPay, boolean PremNeedPay, boolean PremCanPlay, boolean DefaultCanPlay) {
        this.isFree = true;
        this.priceToMinute = priceToMinute;
        this.DefaultNeedPay = DefaultNeedPay;
        this.PremNeedPay = PremNeedPay;
        this.PremCanPlay = PremCanPlay;
        this.DefaultCanPlay = DefaultCanPlay;
    }

    public boolean isDefaultNeedPay() {
        return DefaultNeedPay;
    }

    public boolean isPremNeedPay() {
        return PremNeedPay;
    }

    public boolean isPremCanPlay() {
        return PremCanPlay;
    }

    public boolean isDefaultCanPlay() {
        return DefaultCanPlay;
    }

    public void setDefaultNeedPay(boolean defaultNeedPay) {
        DefaultNeedPay = defaultNeedPay;
    }

    public void setPremNeedPay(boolean premNeedPay) {
        PremNeedPay = premNeedPay;
    }

    public void setPremCanPlay(boolean premCanPlay) {
        PremCanPlay = premCanPlay;
    }

    public void setDefaultCanPlay(boolean defaultCanPlay) {
        DefaultCanPlay = defaultCanPlay;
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
