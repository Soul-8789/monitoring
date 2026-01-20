//package com.example.syntheticmonitoring.assertions;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class StepAssertion {
//
//    // ---------- FIELDS ----------
//    private AssertionType type;          // BODY, HEADER, RESPONSE_TIME, STATUS_CODE
//    private AssertionOperator operator;  // CONTAINS, MATCHES, etc
//    private String name;                 // header name / jsonpath / xpath / body
//    private Object value;                // expected value or regex or number
//    private Map<String, Object> options; // optional (jsonpath, xpath options)
//
//    // ---------- NO-ARGS CONSTRUCTOR (CRITICAL FOR JACKSON) ----------
//    public StepAssertion() {
//        // Initialize options to avoid null issues
//        this.options = new HashMap<>();
//    }
//
//    // ---------- OPTIONAL ALL-ARGS CONSTRUCTOR ----------
//    public StepAssertion(AssertionType type, AssertionOperator operator, String name, Object value, Map<String, Object> options) {
//        this.type = type;
//        this.operator = operator;
//        this.name = name;
//        this.value = value;
//        this.options = options != null ? options : new HashMap<>();
//    }
//
//    // ---------- GETTERS & SETTERS ----------
//    public AssertionType getType() {
//        return type;
//    }
//
//    public void setType(AssertionType type) {
//        this.type = type;
//    }
//
//    public AssertionOperator getOperator() {
//        return operator;
//    }
//
//    public void setOperator(AssertionOperator operator) {
//        this.operator = operator;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public Object getValue() {
//        return value;
//    }
//
//    public void setValue(Object value) {
//        this.value = value;
//    }
//
//    public Map<String, Object> getOptions() {
//        return options;
//    }
//
//    public void setOptions(Map<String, Object> options) {
//        this.options = options != null ? options : new HashMap<>();
//    }
//
//    // ---------- HELPER METHODS ----------
//
//    /**
//     * Used by MonitorService when converting assertions back to DTO/JSON
//     */
//    public String getTarget() {
//        return name;
//    }
//
//    /**
//     * Convert assertion → Map (for API responses & storage compatibility)
//     */
//    public Map<String, Object> toMap() {
//        Map<String, Object> map = new HashMap<>();
//        if (type != null) map.put("type", type.name());
//        if (operator != null) map.put("operator", operator.name());
//        map.put("value", value);
//
//        if (options != null && !options.isEmpty()) {
//            map.put("options", options);
//        }
//        return map;
//    }
//
//    /**
//     * Convert incoming request map → StepAssertion
//     */
//    @SuppressWarnings("unchecked")
//    public static StepAssertion fromMap(String name, Map<String, Object> map) {
//        StepAssertion assertion = new StepAssertion();
//        assertion.setName(name);
//
//        if (map.containsKey("type"))
//            assertion.setType(AssertionType.valueOf(map.get("type").toString().toUpperCase()));
//
//        if (map.containsKey("operator"))
//            assertion.setOperator(AssertionOperator.valueOf(map.get("operator").toString().toUpperCase()));
//
//        assertion.setValue(map.get("value"));
//
//        if (map.containsKey("options")) {
//            assertion.setOptions((Map<String, Object>) map.get("options"));
//        }
//
//        return assertion;
//    }
//}




package com.example.syntheticmonitoring.assertions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.HashMap;
import java.util.Map;

public class StepAssertion {

    // ---------- FIELDS ----------
    private AssertionType type;          // BODY, HEADER, RESPONSE_TIME, STATUS_CODE
    private AssertionOperator operator;  // CONTAINS, MATCHES, etc
    private String name;                 // header name / jsonpath / xpath / body
    private Object value;                // expected value or regex or number
    private Map<String, Object> options; // optional (jsonpath, xpath options)

    // ---------- NO-ARGS CONSTRUCTOR (CRITICAL FOR JACKSON) ----------
    public StepAssertion() {
        this.options = new HashMap<>();
    }

    // ---------- ALL-ARGS CONSTRUCTOR FOR EASY CREATION ----------
    @JsonCreator
    public StepAssertion(
            @JsonProperty("type") AssertionType type,
            @JsonProperty("operator") AssertionOperator operator,
            @JsonProperty("name") String name,
            @JsonProperty("value") Object value,
            @JsonProperty("options") Map<String, Object> options
    ) {
        this.type = type;
        this.operator = operator;
        this.name = name;
        this.value = value;
        this.options = options != null ? options : new HashMap<>();
    }

    // ---------- GETTERS & SETTERS ----------
    public AssertionType getType() {
        return type;
    }

    public void setType(AssertionType type) {
        this.type = type;
    }

    public AssertionOperator getOperator() {
        return operator;
    }

    public void setOperator(AssertionOperator operator) {
        this.operator = operator;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public Map<String, Object> getOptions() {
        return options;
    }

    public void setOptions(Map<String, Object> options) {
        this.options = options != null ? options : new HashMap<>();
    }

    // ---------- HELPER METHODS ----------

    /**
     * Used by MonitorService when converting assertions back to DTO/JSON
     */
    public String getTarget() {
        return name;
    }

    /**
     * Convert assertion → Map (for API responses & storage compatibility)
     */
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        if (type != null) map.put("type", type.name());
        if (operator != null) map.put("operator", operator.name());
        map.put("value", value);
        if (options != null && !options.isEmpty()) {
            map.put("options", options);
        }
        return map;
    }

    /**
     * Convert incoming request map → StepAssertion
     */
    @SuppressWarnings("unchecked")
    public static StepAssertion fromMap(String name, Map<String, Object> map) {
        StepAssertion assertion = new StepAssertion();
        assertion.setName(name);

        if (map.containsKey("type"))
            assertion.setType(AssertionType.valueOf(map.get("type").toString().toUpperCase()));

        if (map.containsKey("operator"))
            assertion.setOperator(AssertionOperator.valueOf(map.get("operator").toString().toUpperCase()));

        assertion.setValue(map.get("value"));

        if (map.containsKey("options") && map.get("options") instanceof Map) {
            assertion.setOptions((Map<String, Object>) map.get("options"));
        }

        return assertion;
    }
}
