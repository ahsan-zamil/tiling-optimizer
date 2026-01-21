package com.tiling.optimizer.service;

import com.tiling.optimizer.model.Tile;
import com.tiling.optimizer.model.TilingRequest;
import com.tiling.optimizer.model.TilingResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TilingService {

    /**
     * Optimizes tile selection to minimize cost for covering a rectangular room.
     * 
     * Algorithm:
     * 1. For each tile type, calculate the number of tiles needed
     * 2. Calculate tiles along length: ceil(length / tileSide)
     * 3. Calculate tiles along width: ceil(width / tileSide)
     * 4. Total tiles = tilesAlongLength * tilesAlongWidth
     * 5. Total cost = totalTiles * costPerTile
     * 6. Select the tile type with minimum cost
     * 
     * @param request Room dimensions and tile specifications
     * @return Optimal tile counts and minimum total cost
     */
    public TilingResponse optimize(TilingRequest request) {
        double length = request.getLength();
        double width = request.getWidth();
        List<Tile> tiles = request.getTiles();

        int[] tileCounts = new int[3];
        double[] totalCosts = new double[3];

        // Calculate cost for each tile type
        for (int i = 0; i < tiles.size(); i++) {
            Tile tile = tiles.get(i);

            // Calculate tiles needed along each dimension
            int tilesAlongLength = (int) Math.ceil(length / tile.getSide());
            int tilesAlongWidth = (int) Math.ceil(width / tile.getSide());

            // Total tiles needed
            int totalTiles = tilesAlongLength * tilesAlongWidth;

            // Total cost
            double cost = totalTiles * tile.getCost();

            tileCounts[i] = totalTiles;
            totalCosts[i] = cost;
        }

        // Pad with zeros if fewer than 3 tile types provided
        for (int i = tiles.size(); i < 3; i++) {
            tileCounts[i] = 0;
            totalCosts[i] = Double.MAX_VALUE;
        }

        // Find the minimum cost option
        int minIndex = 0;
        double minCost = totalCosts[0];

        for (int i = 1; i < 3; i++) {
            if (totalCosts[i] < minCost) {
                minCost = totalCosts[i];
                minIndex = i;
            }
        }

        // Prepare response with only the optimal tile type having non-zero count
        TilingResponse response = new TilingResponse();
        response.setTilesA(minIndex == 0 ? tileCounts[0] : 0);
        response.setTilesB(minIndex == 1 ? tileCounts[1] : 0);
        response.setTilesC(minIndex == 2 ? tileCounts[2] : 0);
        response.setTotalCost(minCost);

        return response;
    }
}
