package com.example.Analytics_Service.enums;

public enum Status {
    NORMAL("normal"),
    OVERSPEEDING("overspeeding"),
    LOW_FUEL("low_fuel");

    private String value;

    Status(String value){
        this.value = value;
    }

    String getValue() {return value;}
}
