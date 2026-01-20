package com.example.syntheticmonitoring.dto;

import com.example.syntheticmonitoring.apitest.dto.ApiTestStepDTO;

import java.util.List;
import java.util.UUID;

public class ApiTestMonitorDTO {

    private UUID id;
    private String name;
    private Integer frequencySeconds;
    private Boolean enabled;
    private List<com.example.syntheticmonitoring.apitest.dto.ApiTestStepDTO> steps;

    // getters & setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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

    public List<ApiTestStepDTO> getSteps() {
        return steps;
    }

    public void setSteps(List<ApiTestStepDTO> steps) {
        this.steps = steps;
    }
}
