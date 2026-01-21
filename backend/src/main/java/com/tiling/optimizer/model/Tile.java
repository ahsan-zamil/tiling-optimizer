package com.tiling.optimizer.model;

import jakarta.validation.constraints.Positive;

public class Tile {
    @Positive(message = "Tile side must be positive")
    private double side;
    
    @Positive(message = "Tile cost must be positive")
    private double cost;
    
    public Tile() {}
    
    public Tile(double side, double cost) {
        this.side = side;
        this.cost = cost;
    }
    
    public double getSide() {
        return side;
    }
    
    public void setSide(double side) {
        this.side = side;
    }
    
    public double getCost() {
        return cost;
    }
    
    public void setCost(double cost) {
        this.cost = cost;
    }
}
