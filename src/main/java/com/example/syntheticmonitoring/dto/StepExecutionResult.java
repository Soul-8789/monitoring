package com.example.syntheticmonitoring.dto;

import java.util.HashMap;
import java.util.Map;

public class StepExecutionResult {

    private String stepName;
    private int statusCode;
    private long responseTimeMs;
    private String responseBody;
    private boolean assertionPassed;
    private String assertionMessage;

    private Map<String, String> extractedVariables; // optional: variables extracted from response
    private Map<String, Object> requestBody;        // optional: track sent request body
    private Map<String, Object> requestHeaders;     // optional: track request headers

    /* ---------------- CONSTRUCTORS ---------------- */

    // Default constructor
    public StepExecutionResult() {
        this.extractedVariables = new HashMap<>();
        this.requestBody = new HashMap<>();
        this.requestHeaders = new HashMap<>();
    }

    // 6-parameter constructor (for backward compatibility)
    public StepExecutionResult(String stepName, int statusCode, long responseTimeMs, String responseBody,
                               boolean assertionPassed, String assertionMessage) {
        this.stepName = stepName;
        this.statusCode = statusCode;
        this.responseTimeMs = responseTimeMs;
        this.responseBody = responseBody;
        this.assertionPassed = assertionPassed;
        this.assertionMessage = assertionMessage;
        this.extractedVariables = new HashMap<>();
        this.requestBody = new HashMap<>();
        this.requestHeaders = new HashMap<>();
    }

    // Full 9-parameter constructor
    public StepExecutionResult(String stepName, int statusCode, long responseTimeMs, String responseBody,
                               boolean assertionPassed, String assertionMessage,
                               Map<String, String> extractedVariables,
                               Map<String, Object> requestBody,
                               Map<String, Object> requestHeaders) {
        this.stepName = stepName;
        this.statusCode = statusCode;
        this.responseTimeMs = responseTimeMs;
        this.responseBody = responseBody;
        this.assertionPassed = assertionPassed;
        this.assertionMessage = assertionMessage;
        this.extractedVariables = extractedVariables != null ? extractedVariables : new HashMap<>();
        this.requestBody = requestBody != null ? requestBody : new HashMap<>();
        this.requestHeaders = requestHeaders != null ? requestHeaders : new HashMap<>();
    }

    /* ---------------- GETTERS & SETTERS ---------------- */

    public String getStepName() {
        return stepName;
    }

    public void setStepName(String stepName) {
        this.stepName = stepName;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public long getResponseTimeMs() {
        return responseTimeMs;
    }

    public void setResponseTimeMs(long responseTimeMs) {
        this.responseTimeMs = responseTimeMs;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public boolean isAssertionPassed() {
        return assertionPassed;
    }

    public void setAssertionPassed(boolean assertionPassed) {
        this.assertionPassed = assertionPassed;
    }

    public String getAssertionMessage() {
        return assertionMessage;
    }

    public void setAssertionMessage(String assertionMessage) {
        this.assertionMessage = assertionMessage;
    }

    public Map<String, String> getExtractedVariables() {
        return extractedVariables;
    }

    public void setExtractedVariables(Map<String, String> extractedVariables) {
        this.extractedVariables = extractedVariables != null ? extractedVariables : new HashMap<>();
    }

    public Map<String, Object> getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(Map<String, Object> requestBody) {
        this.requestBody = requestBody != null ? requestBody : new HashMap<>();
    }

    public Map<String, Object> getRequestHeaders() {
        return requestHeaders;
    }

    public void setRequestHeaders(Map<String, Object> requestHeaders) {
        this.requestHeaders = requestHeaders != null ? requestHeaders : new HashMap<>();
    }
}
