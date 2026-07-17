package com.example.evcharge;

public class Connector {

    private String type;
    private String power;
    private String status;

    public Connector(String type, String power, String status) {
        this.type = type;
        this.power = power;
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public String getPower() {
        return power;
    }

    public String getStatus() {
        return status;
    }
}