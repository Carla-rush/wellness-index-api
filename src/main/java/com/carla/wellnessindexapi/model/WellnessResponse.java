package com.carla.wellnessindexapi.model;

import java.util.List;

public class WellnessResponse {

    private int wellnessIndex;
    private String capacity;
    private String mainDrains;
    private String priorityToSupport;
    private String recommendedTool;
    private List<String> secondarySupports;
    private List<String> recommendedTools;

    public WellnessResponse() {
    }

    public WellnessResponse(int wellnessIndex,
                            String capacity,
                            String mainDrains,
                            String priorityToSupport,
                            String recommendedTool,
                            List<String> secondarySupports,
                            List<String> recommendedTools) {
        this.wellnessIndex = wellnessIndex;
        this.capacity = capacity;
        this.mainDrains = mainDrains;
        this.priorityToSupport = priorityToSupport;
        this.recommendedTool = recommendedTool;
        this.secondarySupports = secondarySupports;
        this.recommendedTools = recommendedTools;
    }

    public int getWellnessIndex() {
        return wellnessIndex;
    }

    public void setWellnessIndex(int wellnessIndex) {
        this.wellnessIndex = wellnessIndex;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getMainDrains() {
        return mainDrains;
    }

    public void setMainDrains(String mainDrains) {
        this.mainDrains = mainDrains;
    }

    public String getPriorityToSupport() {
        return priorityToSupport;
    }

    public void setPriorityToSupport(String priorityToSupport) {
        this.priorityToSupport = priorityToSupport;
    }

    public String getRecommendedTool() {
        return recommendedTool;
    }

    public void setRecommendedTool(String recommendedTool) {
        this.recommendedTool = recommendedTool;
    }

    public List<String> getSecondarySupports() {
        return secondarySupports;
    }

    public void setSecondarySupports(List<String> secondarySupports) {
        this.secondarySupports = secondarySupports;
    }

    public List<String> getRecommendedTools() {
        return recommendedTools;
    }

    public void setRecommendedTools(List<String> recommendedTools) {
        this.recommendedTools = recommendedTools;
    }
}