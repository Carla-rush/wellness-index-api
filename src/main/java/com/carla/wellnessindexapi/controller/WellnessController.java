package com.carla.wellnessindexapi.controller;

import com.carla.wellnessindexapi.model.WellnessRequest;
import com.carla.wellnessindexapi.model.WellnessResponse;
import com.carla.wellnessindexapi.service.WellnessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wellness")
public class WellnessController {

    private final WellnessService wellnessService;

    @Autowired
    public WellnessController(WellnessService wellnessService) {
        this.wellnessService = wellnessService;
    }

    @PostMapping("/calculate")
    public WellnessResponse calculateWellness(@RequestBody WellnessRequest request) {
        return wellnessService.calculateWellness(request);
    }

}