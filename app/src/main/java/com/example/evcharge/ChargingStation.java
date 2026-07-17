package com.example.evcharge;

public class ChargingStation {

    private String name;
    private String location;
    private int slots;

    private String chargerType;
    private String power;
    private String vehicleType;

    private double lat;
    private double lng;

    private double pricePerKwh;

    // Empty constructor (Firebase)
    public ChargingStation() {
    }

    // Correct constructor
    public ChargingStation(String name,
                           String location,
                           int slots,
                           String chargerType,
                           String power,
                           String vehicleType,
                           double lat,
                           double lng,
                           double pricePerKwh) {

        this.name = name;
        this.location = location;
        this.slots = slots;
        this.chargerType = chargerType;
        this.power = power;
        this.vehicleType = vehicleType;
        this.lat = lat;
        this.lng = lng;
        this.pricePerKwh = pricePerKwh;
    }

    public String getName() { return name; }

    public String getLocation() { return location; }

    public int getSlots() { return slots; }

    public String getChargerType() { return chargerType; }

    public String getPower() { return power; }

    public String getVehicleType() { return vehicleType; }

    public double getLat() { return lat; }

    public double getLng() { return lng; }

    public double getPricePerKwh() { return pricePerKwh; }
}