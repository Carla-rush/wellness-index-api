package com.carla.wellnessindexapi.service;

import com.carla.wellnessindexapi.model.WellnessRequest;
import com.carla.wellnessindexapi.model.WellnessResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class WellnessService {

    public WellnessResponse calculateWellness(WellnessRequest request) {

        int sleepScore = request.getSleep() * 10;
        int recoveryScore = request.getWorkoutRecovery() * 10;
        int energyScore = request.getEnergy() * 10;
        int focusScore = request.getFocus() * 10;
        int bodyImageScore = request.getBodyImage() * 10;
        int stressScore = (10 - request.getStress()) * 10;
        int cravingsScore = (10 - request.getCravings()) * 10;

        double weightedScore =
                (sleepScore * 0.20) +
                (recoveryScore * 0.15) +
                (stressScore * 0.20) +
                (energyScore * 0.15) +
                (cravingsScore * 0.10) +
                (focusScore * 0.10) +
                (bodyImageScore * 0.10);

        int wellnessIndex = (int) Math.round(weightedScore);

        String capacity = getCapacity(wellnessIndex);
        String mainDrains = getMainDrains(request);
        String priorityToSupport = getPriorityToSupport(request);
        List<String> secondarySupports = getSecondarySupports(request, priorityToSupport);
        List<String> recommendedTools = getRecommendedTools(priorityToSupport, secondarySupports, request);

        return new WellnessResponse(
                wellnessIndex,
                capacity,
                mainDrains,
                priorityToSupport,
                secondarySupports,
                recommendedTools
        );
    }

    private String getCapacity(int wellnessIndex) {
        if (wellnessIndex < 40) return "Low capacity";
        if (wellnessIndex < 70) return "Moderate capacity";
        return "High capacity";
    }

    private String getMainDrains(WellnessRequest request) {
        List<String> drains = new ArrayList<>();

        if (request.getStress() >= 7) drains.add("high stress");
        if (request.getEnergy() <= 4) drains.add("low energy");
        if (request.getCravings() >= 7) drains.add("elevated cravings");
        if (request.getSleep() <= 4) drains.add("poor sleep");
        if (request.getWorkoutRecovery() <= 4) drains.add("low recovery");
        if (request.getFocus() <= 5) drains.add("low focus");
        if (request.getBodyImage() <= 4) drains.add("low body image");

        if (drains.isEmpty()) return "No major drains flagged";
        if (drains.size() == 1) return capitalize(drains.get(0));

        String last = drains.get(drains.size() - 1);
        String rest = String.join(", ", drains.subList(0, drains.size() - 1));
        String joined = drains.size() == 2 ? rest + " and " + last : rest + ", and " + last;
        return capitalize(joined);
    }

    private String getPriorityToSupport(WellnessRequest request) {
        if (request.getBodyImage() <= 3) return "Body image";
        if (request.getBodyImage() <= 4 && request.getStress() >= 7) return "Body image";
        if (request.getStress() >= 8 && request.getCravings() >= 7) return "Stress and overwhelm";
        if (request.getFocus() <= 4 && request.getStress() >= 7) return "Planning and follow-through";
        if (request.getSleep() <= 4 && request.getWorkoutRecovery() <= 5) return "Recovery";
        if (request.getCravings() >= 8) return "Cravings support";
        if (request.getEnergy() <= 4 && request.getFocus() <= 4) return "Planning and follow-through";
        if (request.getStress() >= 7) return "Stress and overwhelm";
        if (request.getSleep() <= 5 || request.getWorkoutRecovery() <= 5) return "Recovery";
        if (request.getFocus() <= 5) return "Planning and follow-through";
        if (request.getCravings() >= 7) return "Cravings support";
        return "Meal consistency";
    }

    private List<String> getSecondarySupports(WellnessRequest request, String priorityToSupport) {
        List<String> supports = new ArrayList<>();

        if (request.getBodyImage() <= 4 && !priorityToSupport.equals("Body image"))
            supports.add("Body image");
        if (request.getStress() >= 7 && !priorityToSupport.equals("Stress and overwhelm"))
            supports.add("Stress and overwhelm");
        if ((request.getFocus() <= 5 || request.getEnergy() <= 4)
                && !priorityToSupport.equals("Planning and follow-through"))
            supports.add("Planning and follow-through");
        if ((request.getSleep() <= 5 || request.getWorkoutRecovery() <= 5)
                && !priorityToSupport.equals("Recovery"))
            supports.add("Recovery");
        if (request.getCravings() >= 7 && !priorityToSupport.equals("Cravings support"))
            supports.add("Cravings support");

        return supports.size() > 2 ? new ArrayList<>(supports.subList(0, 2)) : supports;
    }

    private String getRecommendedTool(String supportArea, WellnessRequest request) {
        return switch (supportArea) {
            case "Body image" -> {
                if (request.getStress() >= 7) yield "CALM Method";
                if (request.getBodyImage() <= 2) yield "Future Self Check";
                yield "IAM Swap";
            }
            case "Stress and overwhelm" -> {
                if (request.getStress() >= 9) yield "Stress toolkit";
                if (request.getCravings() >= 7) yield "CALM Method";
                yield "Observer Technique";
            }
            case "Planning and follow-through" -> {
                if (request.getFocus() <= 3) yield "Implementation intentions";
                if (request.getEnergy() <= 4) yield "Rise & Align";
                yield "Planning your week";
            }
            case "Recovery" -> request.getSleep() <= 3 ? "Morning/evening journal" : "Body Scan";
            case "Cravings support" -> request.getStress() >= 7 ? "CALM Method" : "Cravings";
            case "Meal consistency" -> request.getEnergy() <= 4 ? "Happy Plate Formula" : "Meal planner";
            default -> "Daily journal";
        };
    }

    private List<String> getRecommendedTools(String priorityToSupport,
                                             List<String> secondarySupports,
                                             WellnessRequest request) {
        Set<String> tools = new LinkedHashSet<>();
        tools.add(getRecommendedTool(priorityToSupport, request));
        for (String support : secondarySupports) {
            tools.add(getRecommendedTool(support, request));
        }
        return new ArrayList<>(tools);
    }

    private String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}