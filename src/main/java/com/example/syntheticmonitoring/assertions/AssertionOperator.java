package com.example.syntheticmonitoring.assertions;

public enum AssertionOperator {
    // Body & Header
    CONTAINS,
    DOES_NOT_CONTAIN,
    IS,
    IS_NOT,
    MATCHES,
    DOES_NOT_MATCH,
    JSONPATH,
    XPATH,
    // Response time
    IS_LESS_THAN,
    // Status code
    EQUALS,
    NOT_EQUALS
}
