package com.tiling.optimizer.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public class TilingRequest {
    @Positive(message = "Length must be positive")
    private double length;
    
    @Positive(message = "Width must be positive")
    private double width;
    
    @NotNull(message = "Tiles list cannot be null")
    @Size(min = 1, max = 3, message = "Must provide between 1 and 3 tile types")
    @Valid
    private List<Tile> tiles;
    
    public TilingRequest() {}
    
    public TilingRequest(double length, double width, List<Tile> tiles) {
        this.length = length;
        this.width = width;
        this.tiles = tiles;
    }
    
    public double getLength() {
        return length;
    }
    
    public void setLength(double length) {
        this.length = length;
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        this.width = width;
    }
    
    public List<Tile> getTiles() {
        return tiles;
    }
    
    public void setTiles(List<Tile> tiles) {
        this.tiles = tiles;
    }
}
