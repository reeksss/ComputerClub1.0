package com.example.rterter;

import jakarta.persistence.Entity;

@Entity
public class VipComputer extends AbstractComputer{

    public VipComputer() {};

    public VipComputer(double priceToMinute, boolean DefaultNeedPay, boolean PremNeedPay, boolean PremCanPlay, boolean DefaultCanPlay) {
        this.isFree = true;
        this.priceToMinute = priceToMinute;
        this.DefaultNeedPay = DefaultNeedPay;
        this.PremNeedPay = PremNeedPay;
        this.PremCanPlay = PremCanPlay;
        this.DefaultCanPlay = DefaultCanPlay;
    }
}
