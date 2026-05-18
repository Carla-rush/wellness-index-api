package com.carla.wellnessindexapi.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WellnessRequest {

    @Min(1) @Max(10) private int sleep;
    @Min(1) @Max(10) private int workoutRecovery;
    @Min(1) @Max(10) private int stress;
    @Min(1) @Max(10) private int energy;
    @Min(1) @Max(10) private int cravings;
    @Min(1) @Max(10) private int focus;
    @Min(1) @Max(10) private int bodyImage;
}