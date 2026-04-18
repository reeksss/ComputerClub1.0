package com.example.rterter;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Club {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String address;
    private String password;
    private int totalComputers;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(name = "club_computers", joinColumns = @JoinColumn(name = "club_id"), inverseJoinColumns = @JoinColumn(name = "computer_id"))
    private List<AbstractComputer> computers = new ArrayList<>();

    public Club() {
    }

    public Club(String name, String address, String password) {
        this.name = name;
        this.address = address;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public int getTotalComputers() {
        return totalComputers;
    }

    public List<AbstractComputer> getComputers() {
        return computers;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setTotalComputers(int totalComputers) {
        this.totalComputers = totalComputers;
    }


    public void setComputers(List<AbstractComputer> computers) {
        this.computers = computers;
    }
}

