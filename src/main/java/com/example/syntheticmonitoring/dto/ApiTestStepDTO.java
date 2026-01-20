package com.example.syntheticmonitoring.apitest.dto;

import java.util.Map;

public class ApiTestStepDTO {

    private Integer stepOrder;
    private String name;
    private String method;
    private String url;

    private Map<String, Object> headers;
    private Map<String, Object> body;
    private Map<String, Object> assertions;
    private Map<String, Object> extractors;

    // getters & setters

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
