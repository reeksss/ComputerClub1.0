package com.example.rterter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Player {
    @Id
    @GeneratedValue
    private int id;
    private String nickname;
    private String email;
    private double balance;
    private int level;
    private boolean isPremium;
    private int Plays;
    private int PlaysMore60Min;

    public Player() {}

    public Player(String nickname, String email, double balance, int level) {
        this.nickname = nickname;
        this.email = email;
        this.balance = balance;
        this.level = level;
        this.isPremium = false;
    }

    public void setPlaysMore60Min(int playsMore30Min) {
        PlaysMore60Min = playsMore30Min;
    }

    public int getPlaysMore60Min() {
        return PlaysMore60Min;
    }

    public void setPremium(boolean premium) {
        isPremium = premium;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setPlays(int Plays) {
        this.Plays = Plays;
    }

    public int getPlays() {
        return Plays;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setLeve(int level) {
        this.level = level;
    }

    public int getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    public int getLevel() {
        return level;
    }
}
