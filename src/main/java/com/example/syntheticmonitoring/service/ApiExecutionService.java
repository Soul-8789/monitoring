//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.dto.StepExecutionResult;
//import com.example.syntheticmonitoring.dto.StepRequest;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import okhttp3.*;
//import org.springframework.stereotype.Service;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.util.Map;
//
//@Service
//public class ApiExecutionService {
//
//    private final OkHttpClient client;
//    private final ObjectMapper objectMapper;
//
//    public ApiExecutionService() {
//        this.client = new OkHttpClient();
//        this.objectMapper = new ObjectMapper();
//    }
//
//    public StepExecutionResult executeStep(StepRequest stepRequest) {
//        long startTime = System.currentTimeMillis();
//
//        Request.Builder builder = new Request.Builder().url(stepRequest.getUrl());
//
//        // Add headers
//        if (stepRequest.getHeaders() != null) {
//            stepRequest.getHeaders().forEach((key, value) ->
//                    builder.addHeader(key, value.toString())
//            );
//        }
//
//        // Build request body
//        RequestBody requestBody = null;
//        if (stepRequest.getBody() != null && !stepRequest.getBody().isEmpty()) {
//            try {
//                String jsonBody = objectMapper.writeValueAsString(stepRequest.getBody());
//                requestBody = RequestBody.create(jsonBody, MediaType.parse("application/json"));
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//
//        // Set HTTP method
//        String method = stepRequest.getMethod().toUpperCase();
//        switch (method) {
//            case "GET": builder.get(); break;
//            case "POST": builder.post(requestBody != null ? requestBody : RequestBody.create("", null)); break;
//            case "PUT": builder.put(requestBody != null ? requestBody : RequestBody.create("", null)); break;
//            case "DELETE": builder.delete(requestBody != null ? requestBody : null); break;
//        }
//
//        Request request = builder.build();
//
//        int statusCode = 0;
//        String responseBody = "";
//        try (Response response = client.newCall(request).execute()) {
//            statusCode = response.code();
//            if (response.body() != null) responseBody = response.body().string();
//        } catch (IOException e) {
//            responseBody = e.getMessage();
//            statusCode = 500;
//        }
//
//        long responseTime = System.currentTimeMillis() - startTime;
//
//        // Assertion check
//        boolean assertionPassed = true;
//        String assertionMessage = "All assertions passed";
//
//        if (stepRequest.getAssertions() != null) {
//            for (Map.Entry<String, Object> entry : stepRequest.getAssertions().entrySet()) {
//                String key = entry.getKey();
//                Object expected = entry.getValue();
//
//                if (key.equalsIgnoreCase("status")) {
//                    int expectedStatus = (int) expected;
//                    if (statusCode != expectedStatus) {
//                        assertionPassed = false;
//                        assertionMessage = "Expected status " + expectedStatus + " but got " + statusCode;
//                        break;
//                    }
//                } else if (key.equalsIgnoreCase("bodyContains")) {
//                    String expectedStr = expected.toString();
//                    if (!responseBody.contains(expectedStr)) {
//                        assertionPassed = false;
//                        assertionMessage = "Response body does not contain: " + expectedStr;
//                        break;
//                    }
//                }
//            }
//        }
//
//        StepExecutionResult result = new StepExecutionResult(
//                stepRequest.getName(),
//                statusCode,
//                responseTime,
//                responseBody,
//                assertionPassed,
//                assertionMessage
//        );
//
//        logResult(result);
//        return result;
//    }
//
//    private void logResult(StepExecutionResult result) {
//        try (FileWriter fw = new FileWriter("api_execution.log", true)) {
//            fw.write(String.format(
//                    "{\"stepName\":\"%s\",\"statusCode\":%d,\"responseTimeMs\":%d,\"responseBody\":\"%s\"}%n",
//                    result.getStepName(),
//                    result.getStatusCode(),
//                    result.getResponseTimeMs(),
//                    result.getResponseBody().replace("\n"," ").replace("\"","'")
//            ));
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}



//
//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.dto.StepExecutionResult;
//import com.example.syntheticmonitoring.dto.StepRequest;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import okhttp3.*;
//import org.springframework.stereotype.Service;
//
//import java.io.FileWriter;
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Service
//public class ApiExecutionService {
//
//    private final OkHttpClient client;
//    private final ObjectMapper objectMapper;
//
//    public ApiExecutionService() {
//        this.client = new OkHttpClient();
//        this.objectMapper = new ObjectMapper();
//    }
//
//    /**
//     * Execute a single step with variable replacement and extraction
//     */
//    public StepExecutionResult executeStep(StepRequest stepRequest, Map<String, String> globalVariables) {
//        long startTime = System.currentTimeMillis();
//
//        // Replace variables in URL
//        String url = replaceVariables(stepRequest.getUrl(), globalVariables);
//        Request.Builder builder = new Request.Builder().url(url);
//
//        // Replace variables in headers
//        if (stepRequest.getHeaders() != null) {
//            stepRequest.getHeaders().forEach((key, value) ->
//                    builder.addHeader(
//                            replaceVariables(key, globalVariables),
//                            replaceVariables(value.toString(), globalVariables)
//                    )
//            );
//        }
//
//        // Replace variables in body
//        RequestBody requestBody = null;
//        if (stepRequest.getBody() != null && !stepRequest.getBody().isEmpty()) {
//            try {
//                Map<String, Object> replacedBody = stepRequest.getBody().entrySet().stream()
//                        .collect(Collectors.toMap(
//                                Map.Entry::getKey,
//                                e -> e.getValue() == null ? null : replaceVariables(e.getValue().toString(), globalVariables)
//                        ));
//                String jsonBody = objectMapper.writeValueAsString(replacedBody);
//                requestBody = RequestBody.create(jsonBody, MediaType.parse("application/json"));
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//
//        // Set HTTP method
//        String method = stepRequest.getMethod().toUpperCase();
//        switch (method) {
//            case "GET": builder.get(); break;
//            case "POST": builder.post(requestBody != null ? requestBody : RequestBody.create("", null)); break;
//            case "PUT": builder.put(requestBody != null ? requestBody : RequestBody.create("", null)); break;
//            case "DELETE": builder.delete(requestBody != null ? requestBody : null); break;
//        }
//
//        Request request = builder.build();
//
//        int statusCode = 0;
//        String responseBody = "";
//        try (Response response = client.newCall(request).execute()) {
//            statusCode = response.code();
//            if (response.body() != null) responseBody = response.body().string();
//        } catch (IOException e) {
//            responseBody = e.getMessage();
//            statusCode = 500;
//        }
//
//        long responseTime = System.currentTimeMillis() - startTime;
//
//        // Assertion check
//        boolean assertionPassed = true;
//        String assertionMessage = "All assertions passed";
//
//        if (stepRequest.getAssertions() != null) {
//            for (Map.Entry<String, Object> entry : stepRequest.getAssertions().entrySet()) {
//                String key = entry.getKey();
//                Object expected = entry.getValue();
//
//                if (key.equalsIgnoreCase("status")) {
//                    int expectedStatus = (int) expected;
//                    if (statusCode != expectedStatus) {
//                        assertionPassed = false;
//                        assertionMessage = "Expected status " + expectedStatus + " but got " + statusCode;
//                        break;
//                    }
//                } else if (key.equalsIgnoreCase("bodyContains")) {
//                    String expectedStr = expected.toString();
//                    if (!responseBody.contains(expectedStr)) {
//                        assertionPassed = false;
//                        assertionMessage = "Response body does not contain: " + expectedStr;
//                        break;
//                    }
//                }
//            }
//        }
//
//        // Extract variables for next steps
//        if (stepRequest.getExtractors() != null) {
//            for (Map.Entry<String, Object> entry : stepRequest.getExtractors().entrySet()) {
//                String varName = entry.getKey();
//                // For demo, we just store full response. Later, can implement JSONPath/regex
//                globalVariables.put(varName, responseBody);
//            }
//        }
//
//        StepExecutionResult result = new StepExecutionResult(
//                stepRequest.getName(),
//                statusCode,
//                responseTime,
//                responseBody,
//                assertionPassed,
//                assertionMessage
//        );
//
//        logResult(result);
//        return result;
//    }
//
//    /**
//     * Replace {{variable}} placeholders in string with values from the globalVariables map
//     */
//    private String replaceVariables(String input, Map<String, String> variables) {
//        if (input == null || variables == null) return input;
//
//        String result = input;
//        for (Map.Entry<String, String> entry : variables.entrySet()) {
//            result = result.replace("{{" + entry.getKey() + "}}", entry.getValue());
//        }
//        return result;
//    }
//
//    /**
//     * Log the result to a file
//     */
//    private void logResult(StepExecutionResult result) {
//        try (FileWriter fw = new FileWriter("api_execution.log", true)) {
//            fw.write(String.format(
//                    "{\"stepName\":\"%s\",\"statusCode\":%d,\"responseTimeMs\":%d,\"responseBody\":\"%s\",\"passed\":%b}%n",
//                    result.getStepName(),
//                    result.getStatusCode(),
//                    result.getResponseTimeMs(),
//                    result.getResponseBody().replace("\n"," ").replace("\"","'"),
//                    result.isAssertionPassed()
//            ));
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}

//
//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.dto.StepExecutionResult;
//import com.example.syntheticmonitoring.dto.StepRequest;
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import okhttp3.*;
//import org.springframework.stereotype.Service;
//
//import java.io.FileWriter;
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Service
//public class ApiExecutionService {
//
//    private final OkHttpClient client;
//    private final ObjectMapper objectMapper;
//
//    public ApiExecutionService() {
//        this.client = new OkHttpClient();
//        this.objectMapper = new ObjectMapper();
//    }
//
//    /**
//     * Execute a single step with variable replacement and extraction
//     */
//    public StepExecutionResult executeStep(StepRequest stepRequest, Map<String, String> globalVariables) {
//        long startTime = System.currentTimeMillis();
//
//        // 1️⃣ Replace variables in URL
//        String url = replaceVariables(stepRequest.getUrl(), globalVariables);
//        Request.Builder builder = new Request.Builder().url(url);
//
//        // 2️⃣ Replace variables in headers
//        if (stepRequest.getHeaders() != null) {
//            stepRequest.getHeaders().forEach((key, value) ->
//                    builder.addHeader(
//                            replaceVariables(key, globalVariables),
//                            replaceVariables(value.toString(), globalVariables)
//                    )
//            );
//        }
//
//        // 3️⃣ Replace variables in body
//        RequestBody requestBody = buildRequestBody(stepRequest.getBody(), globalVariables);
//
//        // 4️⃣ Set HTTP method
//        setHttpMethod(builder, stepRequest.getMethod(), requestBody);
//
//        Request request = builder.build();
//
//        // 5️⃣ Execute request
//        int statusCode;
//        String responseBody;
//        try (Response response = client.newCall(request).execute()) {
//            statusCode = response.code();
//            responseBody = response.body() != null ? response.body().string() : "";
//        } catch (IOException e) {
//            statusCode = 500;
//            responseBody = e.getMessage();
//        }
//
//        long responseTime = System.currentTimeMillis() - startTime;
//
//        // 6️⃣ Perform assertion check
//        Map<String, Object> assertions = stepRequest.getAssertions();
//        StepExecutionResult result = evaluateAssertions(stepRequest.getName(), statusCode, responseTime, responseBody, assertions);
//
//        // 7️⃣ Extract variables for next steps
//        extractVariables(stepRequest.getExtractors(), responseBody, globalVariables);
//
//        // 8️⃣ Log result
//        logResult(result);
//
//        return result;
//    }
//
//    /** Build request body with variable replacement */
//    private RequestBody buildRequestBody(Map<String, Object> body, Map<String, String> variables) {
//        if (body == null || body.isEmpty()) return null;
//
//        try {
//            Map<String, Object> replacedBody = body.entrySet().stream()
//                    .collect(Collectors.toMap(
//                            Map.Entry::getKey,
//                            e -> e.getValue() == null ? null : replaceVariables(e.getValue().toString(), variables)
//                    ));
//            String jsonBody = objectMapper.writeValueAsString(replacedBody);
//            return RequestBody.create(jsonBody, MediaType.parse("application/json"));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//    /** Set HTTP method on the OkHttp request builder */
//    private void setHttpMethod(Request.Builder builder, String method, RequestBody body) {
//        switch (method.toUpperCase()) {
//            case "GET" -> builder.get();
//            case "POST" -> builder.post(body != null ? body : RequestBody.create("", null));
//            case "PUT" -> builder.put(body != null ? body : RequestBody.create("", null));
//            case "DELETE" -> builder.delete(body != null ? body : null);
//            default -> throw new IllegalArgumentException("Unsupported HTTP method: " + method);
//        }
//    }
//
//    /** Replace {{variable}} placeholders in a string */
//    private String replaceVariables(String input, Map<String, String> variables) {
//        if (input == null || variables == null) return input;
//        String result = input;
//        for (Map.Entry<String, String> entry : variables.entrySet()) {
//            result = result.replace("{{" + entry.getKey() + "}}", entry.getValue());
//        }
//        return result;
//    }
//
//    /** Evaluate assertions and return StepExecutionResult */
//    private StepExecutionResult evaluateAssertions(String stepName, int statusCode, long responseTime,
//                                                   String responseBody, Map<String, Object> assertions) {
//        boolean passed = true;
//        String message = "All assertions passed";
//
//        if (assertions != null) {
//            for (Map.Entry<String, Object> entry : assertions.entrySet()) {
//                String key = entry.getKey();
//                Object expected = entry.getValue();
//
//                if ("status".equalsIgnoreCase(key)) {
//                    int expectedStatus = (int) expected;
//                    if (statusCode != expectedStatus) {
//                        passed = false;
//                        message = "Expected status " + expectedStatus + " but got " + statusCode;
//                        break;
//                    }
//                } else if ("bodyContains".equalsIgnoreCase(key)) {
//                    if (!responseBody.contains(expected.toString())) {
//                        passed = false;
//                        message = "Response body does not contain: " + expected;
//                        break;
//                    }
//                }
//            }
//        }
//
//        return new StepExecutionResult(stepName, statusCode, responseTime, responseBody, passed, message);
//    }
//
//    /**
//     * Extract variables from response for next steps using JSON path (Datadog style)
//     * Example:
//     * "extractors": { "token": "$.accessToken" }
//     */
//    private void extractVariables(Map<String, Object> extractors, String responseBody, Map<String, String> globalVariables) {
//        if (extractors == null || extractors.isEmpty() || responseBody == null || responseBody.isEmpty()) return;
//
//        try {
//            JsonNode root = objectMapper.readTree(responseBody);
//
//            for (Map.Entry<String, Object> entry : extractors.entrySet()) {
//                String varName = entry.getKey(); // variable name to store
//                String jsonPath = entry.getValue().toString(); // e.g., $.accessToken
//
//                if (jsonPath.startsWith("$.")) {
//                    String[] pathParts = jsonPath.substring(2).split("\\.");
//                    JsonNode currentNode = root;
//                    for (String part : pathParts) {
//                        if (currentNode != null) currentNode = currentNode.get(part);
//                    }
//                    if (currentNode != null && !currentNode.isNull()) {
//                        globalVariables.put(varName, currentNode.asText());
//                    }
//                }
//            }
//        } catch (Exception e) {
//            System.err.println("Variable extraction failed: " + e.getMessage());
//        }
//    }
//
//    /** Log the step execution result to a file */
//    private void logResult(StepExecutionResult result) {
//        try (FileWriter fw = new FileWriter("api_execution.log", true)) {
//            fw.write(String.format(
//                    "{\"stepName\":\"%s\",\"statusCode\":%d,\"responseTimeMs\":%d,\"responseBody\":\"%s\",\"passed\":%b}%n",
//                    result.getStepName(),
//                    result.getStatusCode(),
//                    result.getResponseTimeMs(),
//                    result.getResponseBody().replace("\n", " ").replace("\"", "'"),
//                    result.isAssertionPassed()
//            ));
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}

//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.assertions.AssertionOperator;
//import com.example.syntheticmonitoring.dto.StepExecutionResult;
//import com.example.syntheticmonitoring.dto.StepRequest;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import okhttp3.*;
//import org.springframework.stereotype.Service;
//
//import java.io.FileWriter;
//import java.io.IOException;
//import java.time.Instant;
//import java.util.*;
//import java.util.stream.Collectors;
//
//import static com.example.syntheticmonitoring.assertions.AssertionOperator.*;
//
//@Service
//public class ApiExecutionService {
//
//    private final OkHttpClient client;
//    private final ObjectMapper objectMapper;
//
//    public ApiExecutionService() {
//        this.client = new OkHttpClient();
//        this.objectMapper = new ObjectMapper();
//    }
//
//    /**
//     * Execute a single step with variable replacement, assertions, and extraction
//     */
//    public StepExecutionResult executeStep(StepRequest stepRequest, Map<String, String> globalVariables) {
//        long startTime = System.currentTimeMillis();
//
//        // Replace variables in URL
//        String url = replaceVariables(stepRequest.getUrl(), globalVariables);
//        Request.Builder builder = new Request.Builder().url(url);
//
//        // Replace variables in headers
//        Map<String, Object> replacedHeaders = new HashMap<>();
//        if (stepRequest.getHeaders() != null) {
//            stepRequest.getHeaders().forEach((key, value) -> {
//                String replacedKey = replaceVariables(key, globalVariables);
//                String replacedValue = replaceVariables(value.toString(), globalVariables);
//                builder.addHeader(replacedKey, replacedValue);
//                replacedHeaders.put(replacedKey, replacedValue);
//            });
//        }
//
//        // Replace variables in body
//        Map<String, Object> replacedBody = replaceBodyVariables(stepRequest.getBody(), globalVariables);
//        RequestBody requestBody = buildRequestBody(replacedBody);
//
//        // Set HTTP method
//        setHttpMethod(builder, stepRequest.getMethod(), requestBody);
//        Request request = builder.build();
//
//        // Execute HTTP request
//        int statusCode;
//        String responseBody;
//        try (Response response = client.newCall(request).execute()) {
//            statusCode = response.code();
//            responseBody = response.body() != null ? response.body().string() : "";
//        } catch (IOException e) {
//            statusCode = 500;
//            responseBody = e.getMessage();
//        }
//
//        long responseTime = System.currentTimeMillis() - startTime;
//
//        // Evaluate assertions
//        StepExecutionResult result = evaluateAssertions(
//                stepRequest.getName(),
//                statusCode,
//                responseTime,
//                responseBody,
//                stepRequest.getAssertions()
//        );
//
//
//        // Extract variables for next steps
//        Map<String, String> extractedVars = extractVariables(stepRequest.getExtractors(), responseBody, globalVariables);
//        result.setExtractedVariables(extractedVars);
//
//        // Track request info for structured logging
//        result.setRequestBody(replacedBody);
//        result.setRequestHeaders(replacedHeaders);
//
//        return result;
//    }
//
//    /** Build JSON request body from map */
//    private RequestBody buildRequestBody(Map<String, Object> body) {
//        if (body == null || body.isEmpty()) return null;
//        try {
//            String json = objectMapper.writeValueAsString(body);
//            return RequestBody.create(json, MediaType.parse("application/json"));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//    /** Replace variables in body map recursively */
//    private Map<String, Object> replaceBodyVariables(Map<String, Object> body, Map<String, String> variables) {
//        if (body == null) return new HashMap<>();
//        return body.entrySet().stream()
//                .collect(Collectors.toMap(
//                        Map.Entry::getKey,
//                        e -> e.getValue() == null ? null : replaceVariables(e.getValue().toString(), variables)
//                ));
//    }
//
//    /** Set HTTP method on OkHttp request builder */
//    private void setHttpMethod(Request.Builder builder, String method, RequestBody body) {
//        switch (method.toUpperCase()) {
//            case "GET" -> builder.get();
//            case "POST" -> builder.post(body != null ? body : RequestBody.create("", null));
//            case "PUT" -> builder.put(body != null ? body : RequestBody.create("", null));
//            case "DELETE" -> builder.delete(body != null ? body : null);
//            default -> throw new IllegalArgumentException("Unsupported HTTP method: " + method);
//        }
//    }
//
//    /** Replace {{variable}} placeholders in a string */
//    private String replaceVariables(String input, Map<String, String> variables) {
//        if (input == null || variables == null) return input;
//        String result = input;
//        for (Map.Entry<String, String> entry : variables.entrySet()) {
//            result = result.replace("{{" + entry.getKey() + "}}", entry.getValue());
//        }
//        return result;
//    }
//
//    /** Evaluate step assertions */
//    private StepExecutionResult evaluateAssertions(
//            String stepName,
//            int statusCode,
//            long responseTime,
//            String responseBody,
//            List<com.example.syntheticmonitoring.assertions.StepAssertion> assertions
//    ) {
//        boolean passed = true;
//        String message = "All assertions passed";
//
//        if (assertions != null) {
//            for (var assertion : assertions) {
//                boolean assertionResult = switch (assertion.getType()) {
//
//                    case STATUS_CODE -> evaluateStatusCode(
//                            statusCode,
//                            assertion.getOperator(),
//                            assertion.getValue()
//                    );
//
//                    case RESPONSE_TIME -> evaluateResponseTime(
//                            responseTime,
//                            assertion.getOperator(),
//                            assertion.getValue()
//                    );
//
//                    case BODY -> evaluateBody(
//                            responseBody,
//                            assertion
//                    );
//
//                    case HEADER -> true; // headers already available if needed later
//                };
//
//                if (!assertionResult) {
//                    passed = false;
//                    message = "Assertion failed: " + assertion.getType() + " " + assertion.getOperator();
//                    break;
//                }
//            }
//        }
//
//        return new StepExecutionResult(
//                stepName,
//                statusCode,
//                responseTime,
//                responseBody,
//                passed,
//                message,
//                new HashMap<>(),
//                new HashMap<>(),
//                new HashMap<>()
//        );
//    }
//
//    private boolean evaluateStatusCode(
//            int actual,
//            AssertionOperator operator,
//            Object expected
//    ) {
//        int expectedCode = Integer.parseInt(expected.toString());
//
//        return switch (operator) {
//            case EQUALS -> actual == expectedCode;
//            case NOT_EQUALS -> actual != expectedCode;
//            case MATCHES -> String.valueOf(actual).matches(expected.toString());
//            case DOES_NOT_MATCH -> !String.valueOf(actual).matches(expected.toString());
//            default -> false;
//        };
//    }
//
//
//    private boolean evaluateResponseTime(
//            long actual,
//            AssertionOperator operator,
//            Object expected
//    ) {
//        long expectedMs = Long.parseLong(expected.toString());
//
//        return operator == AssertionOperator.IS_LESS_THAN
//                && actual < expectedMs;
//    }
//
//
//    private boolean evaluateBody(String body, com.example.syntheticmonitoring.assertions.StepAssertion assertion) {
//        if (body == null) return false;
//
//        String expected = assertion.getValue().toString();
//
//        return switch (assertion.getOperator()) {
//            case CONTAINS -> body.contains(expected);
//            case DOES_NOT_CONTAIN -> !body.contains(expected);
//            case MATCHES -> body.matches(expected);
//            case DOES_NOT_MATCH -> !body.matches(expected);
//            default -> false;
//        };
//    }
//
//
//    /** Extract variables from JSON response using $.path */
//    private Map<String, String> extractVariables(Map<String, Object> extractors, String responseBody, Map<String, String> globalVariables) {
//        Map<String, String> extracted = new HashMap<>();
//        if (extractors == null || extractors.isEmpty() || responseBody == null || responseBody.isEmpty()) return extracted;
//
//        try {
//            JsonNode root = objectMapper.readTree(responseBody);
//
//            for (Map.Entry<String, Object> entry : extractors.entrySet()) {
//                String varName = entry.getKey();
//                String jsonPath = entry.getValue().toString();
//
//                if (jsonPath.startsWith("$.")) {
//                    String[] pathParts = jsonPath.substring(2).split("\\.");
//                    JsonNode currentNode = root;
//                    for (String part : pathParts) {
//                        if (currentNode != null) currentNode = currentNode.get(part);
//                    }
//                    if (currentNode != null && !currentNode.isNull()) {
//                        String value = currentNode.asText();
//                        globalVariables.put(varName, value);
//                        extracted.put(varName, value);
//                    }
//                }
//            }
//        } catch (Exception e) {
//            System.err.println("Variable extraction failed: " + e.getMessage());
//        }
//
//        return extracted;
//    }
//
//    /** Build structured monitor execution JSON */
//    public Map<String, Object> buildMonitorExecutionLog(ApiMonitor monitor, List<StepExecutionResult> results) {
//        Map<String, Object> response = new LinkedHashMap<>();
//        response.put("monitorId", monitor.getId());
//        response.put("monitorName", monitor.getName());
//        response.put("monitorType", monitor.getType().name());
//        response.put("frequencySeconds", monitor.getFrequencySeconds());
//        response.put("enabled", monitor.getEnabled());
//
//        List<Map<String, Object>> stepLogs = new ArrayList<>();
//        for (StepExecutionResult stepResult : results) {
//            Map<String, Object> stepMap = new LinkedHashMap<>();
//            stepMap.put("stepName", stepResult.getStepName());
//            stepMap.put("statusCode", stepResult.getStatusCode());
//            stepMap.put("responseTimeMs", stepResult.getResponseTimeMs());
//            stepMap.put("assertionPassed", stepResult.isAssertionPassed());
//            stepMap.put("assertionMessage", stepResult.getAssertionMessage());
//            stepMap.put("requestBody", stepResult.getRequestBody());
//            stepMap.put("requestHeaders", stepResult.getRequestHeaders());
//            stepMap.put("responseBody", stepResult.getResponseBody());
//            stepMap.put("extractedVariables", stepResult.getExtractedVariables());
//            stepLogs.add(stepMap);
//        }
//
//        response.put("steps", stepLogs);
//        return response;
//    }
//
//    /** Log structured monitor execution JSON to file */
//    public void logMonitorExecution(
//            ApiMonitor monitor,
//            List<StepExecutionResult> results,
//            Instant timestamp
//    ) {
//        Map<String, Object> log = buildMonitorExecutionLog(monitor, results);
//        log.put("timestamp", timestamp.toString());
//
//        try (FileWriter fw = new FileWriter("monitor_execution.log", true)) {
//            ObjectMapper mapper = new ObjectMapper();
//            fw.write(mapper.writeValueAsString(log) + "\n");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//    public void logMonitorExecution(
//            ApiMonitor monitor,
//            List<StepExecutionResult> results
//    ) {
//        logMonitorExecution(monitor, results, Instant.now());
//    }
//
//}




package com.example.syntheticmonitoring.service;

import com.example.syntheticmonitoring.dto.StepExecutionResult;
import com.example.syntheticmonitoring.dto.StepRequest;
import com.example.syntheticmonitoring.entity.ApiMonitor;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ApiExecutionService {

    private final OkHttpClient client;
    private final ObjectMapper objectMapper;

    public ApiExecutionService() {
        this.client = new OkHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Execute a single step with variable replacement, assertions, and extraction
     */
    public StepExecutionResult executeStep(StepRequest stepRequest, Map<String, String> globalVariables) {
        long startTime = System.currentTimeMillis();

        // Replace variables in URL
        String url = replaceVariables(stepRequest.getUrl(), globalVariables);
        Request.Builder builder = new Request.Builder().url(url);

        // Replace variables in headers
        Map<String, Object> replacedHeaders = new HashMap<>();
        if (stepRequest.getHeaders() != null) {
            stepRequest.getHeaders().forEach((key, value) -> {
                String replacedKey = replaceVariables(key, globalVariables);
                String replacedValue = replaceVariables(value.toString(), globalVariables);
                builder.addHeader(replacedKey, replacedValue);
                replacedHeaders.put(replacedKey, replacedValue);
            });
        }

        // Replace variables in body
        Map<String, Object> replacedBody = replaceBodyVariables(stepRequest.getBody(), globalVariables);
        RequestBody requestBody = buildRequestBody(replacedBody);

        // Set HTTP method
        setHttpMethod(builder, stepRequest.getMethod(), requestBody);
        Request request = builder.build();

        // Execute HTTP request
        int statusCode;
        String responseBody;
        try (Response response = client.newCall(request).execute()) {
            statusCode = response.code();
            responseBody = response.body() != null ? response.body().string() : "";
        } catch (IOException e) {
            statusCode = 500;
            responseBody = e.getMessage();
        }

        long responseTime = System.currentTimeMillis() - startTime;

        // Evaluate assertions
        StepExecutionResult result = evaluateAssertions(
                stepRequest.getName(),
                statusCode,
                responseTime,
                responseBody,
                stepRequest.getAssertions()
        );

        // Extract variables for next steps
        Map<String, String> extractedVars = extractVariables(stepRequest.getExtractors(), responseBody, globalVariables);
        result.setExtractedVariables(extractedVars);

        // Track request info for structured logging
        result.setRequestBody(replacedBody);
        result.setRequestHeaders(replacedHeaders);

        return result;
    }

    /** Build JSON request body from map */
    private RequestBody buildRequestBody(Map<String, Object> body) {
        if (body == null || body.isEmpty()) return null;
        try {
            String json = objectMapper.writeValueAsString(body);
            return RequestBody.create(json, MediaType.parse("application/json"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /** Replace variables in body map recursively */
    private Map<String, Object> replaceBodyVariables(Map<String, Object> body, Map<String, String> variables) {
        if (body == null) return new HashMap<>();
        return body.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue() == null ? null : replaceVariables(e.getValue().toString(), variables)
                ));
    }

    /** Set HTTP method on OkHttp request builder */
    private void setHttpMethod(Request.Builder builder, String method, RequestBody body) {
        switch (method.toUpperCase()) {
            case "GET" -> builder.get();
            case "POST" -> builder.post(body != null ? body : RequestBody.create("", null));
            case "PUT" -> builder.put(body != null ? body : RequestBody.create("", null));
            case "DELETE" -> builder.delete(body != null ? body : null);
            default -> throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
    }

    /** Replace {{variable}} placeholders in a string */
    private String replaceVariables(String input, Map<String, String> variables) {
        if (input == null || variables == null) return input;
        String result = input;
        for (Map.Entry<String, String> entry : variables.entrySet()) {
            result = result.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        return result;
    }

    /** Evaluate step assertions */
    private StepExecutionResult evaluateAssertions(String stepName, int statusCode, long responseTime,
                                                   String responseBody, Map<String, Object> assertions) {
        boolean passed = true;
        String message = "All assertions passed";

        if (assertions != null) {
            for (Map.Entry<String, Object> entry : assertions.entrySet()) {
                String key = entry.getKey();
                Object expected = entry.getValue();

                if ("status".equalsIgnoreCase(key)) {
                    int expectedStatus = (int) expected;
                    if (statusCode != expectedStatus) {
                        passed = false;
                        message = "Expected status " + expectedStatus + " but got " + statusCode;
                        break;
                    }
                } else if ("bodyContains".equalsIgnoreCase(key)) {
                    if (!responseBody.contains(expected.toString())) {
                        passed = false;
                        message = "Response body does not contain: " + expected;
                        break;
                    }
                }
            }
        }

        return new StepExecutionResult(stepName, statusCode, responseTime, responseBody,
                passed, message, new HashMap<>(), new HashMap<>(), new HashMap<>());
    }

    /** Extract variables from JSON response using $.path */
    private Map<String, String> extractVariables(Map<String, Object> extractors, String responseBody, Map<String, String> globalVariables) {
        Map<String, String> extracted = new HashMap<>();
        if (extractors == null || extractors.isEmpty() || responseBody == null || responseBody.isEmpty()) return extracted;

        try {
            JsonNode root = objectMapper.readTree(responseBody);

            for (Map.Entry<String, Object> entry : extractors.entrySet()) {
                String varName = entry.getKey();
                String jsonPath = entry.getValue().toString();

                if (jsonPath.startsWith("$.")) {
                    String[] pathParts = jsonPath.substring(2).split("\\.");
                    JsonNode currentNode = root;
                    for (String part : pathParts) {
                        if (currentNode != null) currentNode = currentNode.get(part);
                    }
                    if (currentNode != null && !currentNode.isNull()) {
                        String value = currentNode.asText();
                        globalVariables.put(varName, value);
                        extracted.put(varName, value);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Variable extraction failed: " + e.getMessage());
        }

        return extracted;
    }

    /** Build structured monitor execution JSON */
    public Map<String, Object> buildMonitorExecutionLog(ApiMonitor monitor, List<StepExecutionResult> results) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("monitorId", monitor.getId());
        response.put("monitorName", monitor.getName());
        response.put("monitorType", monitor.getType().name());
        response.put("frequencySeconds", monitor.getFrequencySeconds());
        response.put("enabled", monitor.getEnabled());

        List<Map<String, Object>> stepLogs = new ArrayList<>();
        for (StepExecutionResult stepResult : results) {
            Map<String, Object> stepMap = new LinkedHashMap<>();
            stepMap.put("stepName", stepResult.getStepName());
            stepMap.put("statusCode", stepResult.getStatusCode());
            stepMap.put("responseTimeMs", stepResult.getResponseTimeMs());
            stepMap.put("assertionPassed", stepResult.isAssertionPassed());
            stepMap.put("assertionMessage", stepResult.getAssertionMessage());
            stepMap.put("requestBody", stepResult.getRequestBody());
            stepMap.put("requestHeaders", stepResult.getRequestHeaders());
            stepMap.put("responseBody", stepResult.getResponseBody());
            stepMap.put("extractedVariables", stepResult.getExtractedVariables());
            stepLogs.add(stepMap);
        }

        response.put("steps", stepLogs);
        return response;
    }

    /** Log structured monitor execution JSON to file */
    /** Log structured monitor execution JSON to file */
    public void logMonitorExecution(
            ApiMonitor monitor,
            List<StepExecutionResult> results,
            Instant timestamp
    ) {
        Map<String, Object> log = buildMonitorExecutionLog(monitor, results);
        log.put("timestamp", timestamp.toString());

        try (FileWriter fw = new FileWriter("monitor_execution.log", true)) {
            ObjectMapper mapper = new ObjectMapper();
            fw.write(mapper.writeValueAsString(log) + "\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void logMonitorExecution(
            ApiMonitor monitor,
            List<StepExecutionResult> results
    ) {
        logMonitorExecution(monitor, results, Instant.now());
    }


}
