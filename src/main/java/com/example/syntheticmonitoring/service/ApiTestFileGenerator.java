package com.example.syntheticmonitoring.service;

import com.example.syntheticmonitoring.dto.ApiTestMonitorDTO;
import com.example.syntheticmonitoring.apitest.dto.ApiTestStepDTO;
import com.example.syntheticmonitoring.entity.ApiMonitor;
import com.example.syntheticmonitoring.entity.ApiStep;
import com.example.syntheticmonitoring.repository.ApiMonitorRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class ApiTestFileGenerator {

    private final ApiMonitorRepository monitorRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ApiTestFileGenerator(ApiMonitorRepository monitorRepository) {
        this.monitorRepository = monitorRepository;
    }

    public void generate(String filePath) {
        try {
            // 1️⃣ Fetch monitors with steps
            List<ApiMonitor> monitors = monitorRepository.findAll();

            // 2️⃣ Convert Entity → DTO
            List<ApiTestMonitorDTO> testMonitors = monitors.stream()
                    .map(this::toDto)
                    .toList();

            // 3️⃣ Write JSON file
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(filePath), testMonitors);

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate API test file", e);
        }
    }

    private ApiTestMonitorDTO toDto(ApiMonitor monitor) {
        ApiTestMonitorDTO dto = new ApiTestMonitorDTO();
        dto.setId(monitor.getId());
        dto.setName(monitor.getName());
        dto.setFrequencySeconds(monitor.getFrequencySeconds());
        dto.setEnabled(monitor.getEnabled());

        List<ApiTestStepDTO> steps = monitor.getSteps().stream()
                .map(this::toStepDto)
                .toList();

        dto.setSteps(steps);
        return dto;
    }

    private ApiTestStepDTO toStepDto(ApiStep step) {
        ApiTestStepDTO dto = new ApiTestStepDTO();
        dto.setStepOrder(step.getStepOrder());
        dto.setName(step.getName());
        dto.setMethod(step.getMethod());
        dto.setUrl(step.getUrl());
        dto.setHeaders(step.getHeaders());
        dto.setBody(step.getBody());
        dto.setAssertions(step.getAssertions());
        dto.setExtractors(step.getExtractors());
        return dto;
    }
}
