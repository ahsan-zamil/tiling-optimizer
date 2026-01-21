package com.tiling.optimizer.service;

import com.tiling.optimizer.model.Tile;
import com.tiling.optimizer.model.TilingRequest;
import com.tiling.optimizer.model.TilingResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TilingServiceTest {

    @Autowired
    private TilingService tilingService;

    @Test
    void testOptimize_SampleFromProblemStatement() {
        // Given: Room 6x4, Tiles A(1,2), B(2,3), C(3,6)
        TilingRequest request = new TilingRequest(
                6.0,
                4.0,
                Arrays.asList(
                        new Tile(1, 2),
                        new Tile(2, 3),
                        new Tile(3, 6)));

        // When
        TilingResponse response = tilingService.optimize(request);

        // Then
        // Tile A: ceil(6/1) * ceil(4/1) = 6*4 = 24 tiles, cost = 48
        // Tile B: ceil(6/2) * ceil(4/2) = 3*2 = 6 tiles, cost = 18 ✓
        // Tile C: ceil(6/3) * ceil(4/3) = 2*2 = 4 tiles, cost = 24
        // Minimum is Tile B
        assertEquals(0, response.getTilesA());
        assertEquals(6, response.getTilesB());
        assertEquals(0, response.getTilesC());
        assertEquals(18.0, response.getTotalCost(), 0.01);
    }

    @Test
    void testOptimize_AllTilesSameSize() {
        // Given: Square room 4x4, all tiles size 2 with different costs
        TilingRequest request = new TilingRequest(
                4.0,
                4.0,
                Arrays.asList(
                        new Tile(2, 5),
                        new Tile(2, 3), // Cheapest
                        new Tile(2, 4)));

        // When
        TilingResponse response = tilingService.optimize(request);

        // Then: All need 4 tiles, but B is cheapest at $12
        assertEquals(0, response.getTilesA());
        assertEquals(4, response.getTilesB());
        assertEquals(0, response.getTilesC());
        assertEquals(12.0, response.getTotalCost(), 0.01);
    }

    @Test
    void testOptimize_LargerTileCheaper() {
        // Given: Room 10x10, larger tile is cheaper overall
        TilingRequest request = new TilingRequest(
                10.0,
                10.0,
                Arrays.asList(
                        new Tile(1, 1), // 100 tiles, cost = 100
                        new Tile(2, 2), // 25 tiles, cost = 50
                        new Tile(5, 10) // 4 tiles, cost = 40 ✓
                ));

        // When
        TilingResponse response = tilingService.optimize(request);

        // Then
        assertEquals(0, response.getTilesA());
        assertEquals(0, response.getTilesB());
        assertEquals(4, response.getTilesC());
        assertEquals(40.0, response.getTotalCost(), 0.01);
    }

    @Test
    void testOptimize_SmallRoom() {
        // Given: Small room 1x1 with fractional tiles
        TilingRequest request = new TilingRequest(
                1.0,
                1.0,
                Arrays.asList(
                        new Tile(0.5, 5), // 4 tiles, cost = 20
                        new Tile(1, 8), // 1 tile, cost = 8 ✓
                        new Tile(2, 15) // 1 tile, cost = 15
                ));

        // When
        TilingResponse response = tilingService.optimize(request);

        // Then
        assertEquals(0, response.getTilesA());
        assertEquals(1, response.getTilesB());
        assertEquals(0, response.getTilesC());
        assertEquals(8.0, response.getTotalCost(), 0.01);
    }

    @Test
    void testOptimize_NonSquareRoom() {
        // Given: Rectangular room 7x3
        TilingRequest request = new TilingRequest(
                7.0,
                3.0,
                Arrays.asList(
                        new Tile(1, 1), // 21 tiles, cost = 21
                        new Tile(2, 3), // 8 tiles, cost = 24
                        new Tile(3, 7) // 6 tiles, cost = 42
                ));

        // When
        TilingResponse response = tilingService.optimize(request);

        // Then: Tile A is cheapest
        assertEquals(21, response.getTilesA());
        assertEquals(0, response.getTilesB());
        assertEquals(0, response.getTilesC());
        assertEquals(21.0, response.getTotalCost(), 0.01);
    }

    @Test
    void testOptimize_OnlyOneTileType() {
        // Given: Only one tile type provided
        TilingRequest request = new TilingRequest(
                4.0,
                4.0,
                Arrays.asList(new Tile(2, 5)));

        // When
        TilingResponse response = tilingService.optimize(request);

        // Then: Should use that tile type
        assertEquals(4, response.getTilesA());
        assertEquals(0, response.getTilesB());
        assertEquals(0, response.getTilesC());
        assertEquals(20.0, response.getTotalCost(), 0.01);
    }
}
