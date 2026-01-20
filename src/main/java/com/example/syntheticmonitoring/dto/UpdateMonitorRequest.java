package com.example.syntheticmonitoring.dto;



import java.util.List;


public class UpdateMonitorRequest {

    private String name;
    private Integer frequencySeconds;
    private Boolean enabled;
    private StepRequest step;
    private List<StepRequest> steps; // full replace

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

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public List<StepRequest> getSteps() {
        return steps;
    }

    public void setSteps(List<StepRequest> steps) {
        this.steps = steps;
    }

    public StepRequest getStep() {
        return step;
    }

    public void setStep(StepRequest step) {
        this.step = step;
    }
}

