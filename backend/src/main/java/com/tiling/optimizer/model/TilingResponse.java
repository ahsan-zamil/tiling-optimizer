package com.tiling.optimizer.model;

public class TilingResponse {
    private int tilesA;
    private int tilesB;
    private int tilesC;
    private double totalCost;

    public TilingResponse() {
    }

    public TilingResponse(int tilesA, int tilesB, int tilesC, double totalCost) {
        this.tilesA = tilesA;
        this.tilesB = tilesB;
        this.tilesC = tilesC;
        this.totalCost = totalCost;
    }

    public int getTilesA() {
        return tilesA;
    }

    public void setTilesA(int tilesA) {
        this.tilesA = tilesA;
    }

    public int getTilesB() {
        return tilesB;
    }

    public void setTilesB(int tilesB) {
        this.tilesB = tilesB;
    }

    public int getTilesC() {
        return tilesC;
    }

    public void setTilesC(int tilesC) {
        this.tilesC = tilesC;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
}
