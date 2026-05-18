package com.carla.wellnessindexapi.controller;

import com.carla.wellnessindexapi.model.WellnessRequest;
import com.carla.wellnessindexapi.model.WellnessResponse;
import com.carla.wellnessindexapi.service.WellnessService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wellness")
public class WellnessController {

    private final WellnessService wellnessService;

    public WellnessController(WellnessService wellnessService) {
        this.wellnessService = wellnessService;
    }

    @PostMapping("/calculate")
    public WellnessResponse calculateWellness(@Valid @RequestBody WellnessRequest request) {
        return wellnessService.calculateWellness(request);
    }
}