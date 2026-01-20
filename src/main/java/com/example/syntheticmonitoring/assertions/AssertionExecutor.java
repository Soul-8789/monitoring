package com.example.syntheticmonitoring.assertions;

import com.jayway.jsonpath.JsonPath;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class AssertionExecutor {

    public static boolean executeAssertions(List<StepAssertion> assertions, String responseBody, Map<String, String> headers, int statusCode, long responseTimeMs) {
        for (StepAssertion assertion : assertions) {
            switch (assertion.getType()) {
                case BODY -> {
                    if (!checkBodyAssertion(responseBody, assertion)) return false;
                }
                case HEADER -> {
                    if (!checkHeaderAssertion(headers, assertion)) return false;
                }
                case STATUS_CODE -> {
                    if (!checkStatusCodeAssertion(statusCode, assertion)) return false;
                }
                case RESPONSE_TIME -> {
                    if (!checkResponseTimeAssertion(responseTimeMs, assertion)) return false;
                }
            }
        }
        return true;
    }

    private static boolean checkBodyAssertion(String body, StepAssertion assertion) {
        String value = assertion.getValue().toString();
        switch (assertion.getOperator()) {
            case CONTAINS -> { return body.contains(value); }
            case DOES_NOT_CONTAIN -> { return !body.contains(value); }
            case IS -> { return body.equals(value); }
            case IS_NOT -> { return !body.equals(value); }
            case MATCHES -> { return Pattern.matches(value, body); }
            case DOES_NOT_MATCH -> { return !Pattern.matches(value, body); }
            case JSONPATH -> {
                String path = assertion.getName();
                Object actual = JsonPath.read(body, path);
                return actual != null && actual.toString().equals(value);
            }
            case XPATH -> {
                try {
                    Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                            .parse(new java.io.ByteArrayInputStream(body.getBytes()));
                    javax.xml.xpath.XPath xpath = javax.xml.xpath.XPathFactory.newInstance().newXPath();
                    String result = xpath.evaluate(assertion.getName(), doc);
                    return result.equals(value);
                } catch (Exception e) {
                    return false;
                }
            }
            default -> throw new IllegalArgumentException("Unsupported body operator: " + assertion.getOperator());
        }
    }

    private static boolean checkHeaderAssertion(Map<String, String> headers, StepAssertion assertion) {
        String name = assertion.getName();
        String value = assertion.getValue().toString();
        String headerVal = headers.getOrDefault(name, "");
        switch (assertion.getOperator()) {
            case CONTAINS -> { return headerVal.contains(value); }
            case DOES_NOT_CONTAIN -> { return !headerVal.contains(value); }
            case IS -> { return headerVal.equals(value); }
            case IS_NOT -> { return !headerVal.equals(value); }
            case MATCHES -> { return Pattern.matches(value, headerVal); }
            case DOES_NOT_MATCH -> { return !Pattern.matches(value, headerVal); }
            default -> throw new IllegalArgumentException("Unsupported header operator: " + assertion.getOperator());
        }
    }

    private static boolean checkStatusCodeAssertion(int statusCode, StepAssertion assertion) {
        int expected = Integer.parseInt(assertion.getValue().toString());
        return switch (assertion.getOperator()) {
            case EQUALS -> statusCode == expected;
            case NOT_EQUALS -> statusCode != expected;
            default -> throw new IllegalArgumentException("Unsupported status code operator: " + assertion.getOperator());
        };
    }

    private static boolean checkResponseTimeAssertion(long responseTimeMs, StepAssertion assertion) {
        int expected = Integer.parseInt(assertion.getValue().toString());
        return switch (assertion.getOperator()) {
            case IS_LESS_THAN -> responseTimeMs < expected;
            default -> throw new IllegalArgumentException("Unsupported response time operator: " + assertion.getOperator());
        };
    }
}
