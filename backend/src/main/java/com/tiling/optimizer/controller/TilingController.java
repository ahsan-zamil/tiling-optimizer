package com.tiling.optimizer.controller;

import com.tiling.optimizer.model.TilingRequest;
import com.tiling.optimizer.model.TilingResponse;
import com.tiling.optimizer.service.TilingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tiling")
@CrossOrigin(origins = "*")
@Validated
public class TilingController {

    private final TilingService tilingService;

    public TilingController(TilingService tilingService) {
        this.tilingService = tilingService;
    }

    /**
     * POST /api/tiling/optimize
     * Calculates the optimal tile configuration for minimum cost coverage.
     * 
     * @param request Valid tiling request with room dimensions and tile specs
     * @return Optimal tile counts and minimum total cost
     */
    @PostMapping("/optimize")
    public ResponseEntity<TilingResponse> optimize(@Valid @RequestBody TilingRequest request) {
        TilingResponse response = tilingService.optimize(request);
        return ResponseEntity.ok(response);
    }
}
