package com.carla.wellnessindexapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WellnessResponse {

    private int wellnessIndex;
    private String capacity;
    private String mainDrains;
    private String priorityToSupport;
    private List<String> secondarySupports;
    private List<String> recommendedTools;
}