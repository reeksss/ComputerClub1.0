package com.example.rterter;

import jakarta.persistence.Entity;

@Entity
public class VipComputer extends AbstractComputer{
    public VipComputer() {};

    public VipComputer(double priceToMinute) {
        this.isFree = true;
        this.priceToMinute = priceToMinute;
    }
}
