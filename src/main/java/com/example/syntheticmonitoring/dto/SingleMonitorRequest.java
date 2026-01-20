package com.example.syntheticmonitoring.dto;

public class SingleMonitorRequest {
    private String name;
    private Integer frequencySeconds;
    private StepRequest step;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getFrequencySeconds() {
        return frequencySeconds;
    }

    public void setFrequencySeconds(Integer frequencySeconds) {
        this.frequencySeconds = frequencySeconds;
    }

    public StepRequest getStep() {
        return step;
    }

    public void setStep(StepRequest step) {
        this.step = step;
    }
}

