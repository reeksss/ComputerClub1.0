package com.example.rterter;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Club {
    @Id
    @GeneratedValue
    int id;
    String name;
    String address;
    int totalComputers;
    int totalVipComputers;
    double costForVipComputers;
    double costForComputerUse;
    @OneToMany(cascade = CascadeType.ALL)
    List<Computer> computers = new ArrayList<>();
    @OneToMany(cascade = CascadeType.ALL)
    List<VipComputer> VipComputers = new ArrayList<>();

    public Club() {}

    public Club(String name, String address, int totalComputers, double costForComputerUse, int totalVipComputers, double costForVipComputers) {
        this.name = name;
        this.address = address;
        this.totalComputers = totalComputers;
        this.costForComputerUse = costForComputerUse;
        this.costForVipComputers = costForVipComputers;
        this.totalVipComputers = totalVipComputers;
    }

    public List<VipComputer> getVipComputers() {
        return VipComputers;
    }

    public void setVipComputers(List<VipComputer> vipComputers) {
        VipComputers = vipComputers;
    }

    public int getTotalVipComputers() {
        return totalVipComputers;
    }

    public double getCostForVipComputers() {
        return costForVipComputers;
    }

    public List<Computer> getComputers() {
        return computers;
    }

    public void setComputers(List<Computer> computers) {
        this.computers = computers;
    }

    public void setCostForVipComputers(double costForVipComputers) {
        this.costForVipComputers = costForVipComputers;
    }

    public void setTotalVipComputers(int totalVipComputers) {
        this.totalVipComputers = totalVipComputers;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getCostForComputerUse() {
        return costForComputerUse;
    }

    public void setCostForComputerUse(double costForComputerUse) {
        this.costForComputerUse = costForComputerUse;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setTotalComputers(int totalComputers) {
        this.totalComputers = totalComputers;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getTotalComputers() {
        return totalComputers;
    }
}
