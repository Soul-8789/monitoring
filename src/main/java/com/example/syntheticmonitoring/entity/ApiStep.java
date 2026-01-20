package com.example.syntheticmonitoring.entity;

import jakarta.persistence.*;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "api_step")

public class ApiStep {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "monitor_id")
    private ApiMonitor monitor;

    @Column(name = "step_order")
    private Integer stepOrder;

    private String name;
    private String method;
    private String url;

    // ✅ JSONB fields (THIS FIXES YOUR ERROR)

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> headers;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> body;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> assertions;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> extractors;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public ApiMonitor getMonitor() {
        return monitor;
    }

    public void setMonitor(ApiMonitor monitor) {
        this.monitor = monitor;
    }

    public Integer getStepOrder() {
        return stepOrder;
    }

    public void setStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Map<String, Object> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, Object> headers) {
        this.headers = headers;
    }

    public Map<String, Object> getBody() {
        return body;
    }

    public void setBody(Map<String, Object> body) {
        this.body = body;
    }

    public Map<String, Object> getAssertions() {
        return assertions;
    }

    public void setAssertions(Map<String, Object> assertions) {
        this.assertions = assertions;
    }

    public Map<String, Object> getExtractors() {
        return extractors;
    }

    public void setExtractors(Map<String, Object> extractors) {
        this.extractors = extractors;
    }
}
//
//package com.example.syntheticmonitoring.entity;
//
//import com.example.syntheticmonitoring.assertions.StepAssertion;
//import com.example.syntheticmonitoring.config.StepAssertionListConverter;
//import jakarta.persistence.*;
//import org.hibernate.annotations.JdbcTypeCode;
//import org.hibernate.type.SqlTypes;
//
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//@Entity
//@Table(name = "api_step")
//public class ApiStep {
//
//    @Id
//    @GeneratedValue
//    private UUID id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "monitor_id")
//    private ApiMonitor monitor;
//
//    @Column(name = "step_order")
//    private Integer stepOrder;
//
//    private String name;
//    private String method;
//    private String url;
//
//    /* ---------- JSONB FIELDS ---------- */
//
//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(columnDefinition = "jsonb")
//    private Map<String, Object> headers;
//
//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(columnDefinition = "jsonb")
//    private Map<String, Object> body;
//
//    /**
//     * Datadog-style assertions
//     */
//
//    @Column(columnDefinition = "jsonb")
//    @Convert(converter = StepAssertionListConverter.class)
//    private List<StepAssertion> assertions;
//
//
//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(columnDefinition = "jsonb")
//    private Map<String, Object> extractors;
//
//    /* ---------- GETTERS & SETTERS ---------- */
//
//    public UUID getId() {
//        return id;
//    }
//
//    public void setId(UUID id) {
//        this.id = id;
//    }
//
//    public ApiMonitor getMonitor() {
//        return monitor;
//    }
//
//    public void setMonitor(ApiMonitor monitor) {
//        this.monitor = monitor;
//    }
//
//    public Integer getStepOrder() {
//        return stepOrder;
//    }
//
//    public void setStepOrder(Integer stepOrder) {
//        this.stepOrder = stepOrder;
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
//    public String getMethod() {
//        return method;
//    }
//
//    public void setMethod(String method) {
//        this.method = method;
//    }
//
//    public String getUrl() {
//        return url;
//    }
//
//    public void setUrl(String url) {
//        this.url = url;
//    }
//
//    public Map<String, Object> getHeaders() {
//        return headers;
//    }
//
//    public void setHeaders(Map<String, Object> headers) {
//        this.headers = headers;
//    }
//
//    public Map<String, Object> getBody() {
//        return body;
//    }
//
//    public void setBody(Map<String, Object> body) {
//        this.body = body;
//    }
//
//    public List<StepAssertion> getAssertions() {
//        return assertions;
//    }
//
//    public void setAssertions(List<StepAssertion> assertions) {
//        this.assertions = assertions != null ? assertions : new ArrayList<>();
//    }
//
//    public Map<String, Object> getExtractors() {
//        return extractors;
//    }
//
//    public void setExtractors(Map<String, Object> extractors) {
//        this.extractors = extractors;
//    }
//}

//
//package com.example.syntheticmonitoring.entity;
//
//import com.example.syntheticmonitoring.assertions.StepAssertion;
//import com.example.syntheticmonitoring.config.JpaJsonMapConverter;
//import jakarta.persistence.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//@Entity
//@Table(name = "api_step")
//public class ApiStep {
//
//    @Id
//    @GeneratedValue
//    private UUID id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "monitor_id")
//    private ApiMonitor monitor;
//
//    @Column(name = "step_order")
//    private Integer stepOrder;
//
//    private String name;
//    private String method;
//    private String url;
//
//    @Column(columnDefinition = "jsonb")
//    @Convert(converter = JpaJsonMapConverter.class)
//    private Map<String, Object> headers;
//
//    @Column(columnDefinition = "jsonb")
//    @Convert(converter = JpaJsonMapConverter.class)
//    private Map<String, Object> body;
//
//    @Column(columnDefinition = "jsonb")
//    @Convert(converter = StepAssertionListConverter.class)
//    private List<StepAssertion> assertions;
//
//    @Column(columnDefinition = "jsonb")
//    @Convert(converter = JpaJsonMapConverter.class)
//    private Map<String, Object> extractors;
//
//    /* ---------- GETTERS & SETTERS ---------- */
//
//    public UUID getId() { return id; }
//    public void setId(UUID id) { this.id = id; }
//
//    public ApiMonitor getMonitor() { return monitor; }
//    public void setMonitor(ApiMonitor monitor) { this.monitor = monitor; }
//
//    public Integer getStepOrder() { return stepOrder; }
//    public void setStepOrder(Integer stepOrder) { this.stepOrder = stepOrder; }
//
//    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }
//
//    public String getMethod() { return method; }
//    public void setMethod(String method) { this.method = method; }
//
//    public String getUrl() { return url; }
//    public void setUrl(String url) { this.url = url; }
//
//    public Map<String, Object> getHeaders() { return headers; }
//    public void setHeaders(Map<String, Object> headers) { this.headers = headers; }
//
//    public Map<String, Object> getBody() { return body; }
//    public void setBody(Map<String, Object> body) { this.body = body; }
//
//    public List<StepAssertion> getAssertions() { return assertions; }
//    public void setAssertions(List<StepAssertion> assertions) { this.assertions = assertions != null ? assertions : new ArrayList<>(); }
//
//    public Map<String, Object> getExtractors() { return extractors; }
//    public void setExtractors(Map<String, Object> extractors) { this.extractors = extractors; }
//}
