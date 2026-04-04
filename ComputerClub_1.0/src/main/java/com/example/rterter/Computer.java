package com.example.rterter;

import jakarta.persistence.Entity;

@Entity
public class Computer extends AbstractComputer{
    public Computer() {};

    public Computer(double priceToMinute) {
        this.isFree = true;
        this.priceToMinute = priceToMinute;
    }
}
