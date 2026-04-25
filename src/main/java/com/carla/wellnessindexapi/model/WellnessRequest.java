package com.carla.wellnessindexapi.model;

public class WellnessRequest {

    private int sleep;
    private int workoutRecovery;
    private int stress;
    private int energy;
    private int cravings;
    private int focus;
    private int bodyImage;

    public WellnessRequest() {
    }

    public WellnessRequest(int sleep, int workoutRecovery, int stress, int energy, int cravings, int focus, int bodyImage) {
        this.sleep = sleep;
        this.workoutRecovery = workoutRecovery;
        this.stress = stress;
        this.energy = energy;
        this.cravings = cravings;
        this.focus = focus;
        this.bodyImage = bodyImage;
    }

    public int getSleep() {
        return sleep;
    }

    public void setSleep(int sleep) {
        this.sleep = sleep;
    }

    public int getWorkoutRecovery() {
        return workoutRecovery;
    }

    public void setWorkoutRecovery(int workoutRecovery) {
        this.workoutRecovery = workoutRecovery;
    }

    public int getStress() {
        return stress;
    }

    public void setStress(int stress) {
        this.stress = stress;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public int getCravings() {
        return cravings;
    }

    public void setCravings(int cravings) {
        this.cravings = cravings;
    }

    public int getFocus() {
        return focus;
    }

    public void setFocus(int focus) {
        this.focus = focus;
    }

    public int getBodyImage() {
        return bodyImage;
    }

    public void setBodyImage(int bodyImage) {
        this.bodyImage = bodyImage;
    }
}