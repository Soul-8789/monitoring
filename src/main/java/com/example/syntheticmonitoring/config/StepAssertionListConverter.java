package com.example.syntheticmonitoring.config;

import com.example.syntheticmonitoring.assertions.StepAssertion;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.List;

@Converter
public class StepAssertionListConverter implements AttributeConverter<List<StepAssertion>, String> {

    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        // Register modules like JavaTimeModule if needed
        mapper.findAndRegisterModules();
    }

    @Override
    public String convertToDatabaseColumn(List<StepAssertion> attribute) {
        try {
            if (attribute == null || attribute.isEmpty()) {
                return "[]"; // always store empty JSON array instead of null
            }
            return mapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to convert StepAssertion list to JSON", e);
        }
    }

    @Override
    public List<StepAssertion> convertToEntityAttribute(String dbData) {
        try {
            if (dbData == null || dbData.isEmpty()) {
                return List.of(); // always return empty list instead of null
            }
            return mapper.readValue(dbData, new TypeReference<List<StepAssertion>>() {});
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to convert JSON to StepAssertion list", e);
        }
    }
}
