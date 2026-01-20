package com.example.syntheticmonitoring.dto;

import java.util.Map;

public class StepRequest {
    private String name;
    private String method;
    private String url;
    private Map<String, Object> headers;
    private Map<String, Object> body;
    private Map<String, Object> assertions;
    private Map<String, Object> extractors;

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
//package com.example.syntheticmonitoring.dto;
//
//import com.example.syntheticmonitoring.assertions.StepAssertion;
//
//import java.util.List;
//import java.util.Map;
//
//public class StepRequest {
//
//    private String name;
//    private String method;
//    private String url;
//
//    private Map<String, Object> headers;
//    private Map<String, Object> body;
//
//    /**
//     * Datadog-style assertions
//     */
//    private List<StepAssertion> assertions;
//
//    private Map<String, Object> extractors;
//
//    /* ---------- GETTERS & SETTERS ---------- */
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
//        this.assertions = assertions;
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
