package com.example.Analytics_Service.enums;

public enum Severity {
    CRITICAL("critical"),
    WARNING("warning");

    private String value;

    Severity(String value) {
        this.value = value;
    }

    String getValue() {return value;}
}
