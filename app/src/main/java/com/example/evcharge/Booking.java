package com.example.evcharge;

public class Booking {

    private String station;
    private String location;
    private String date;
    private String time;

    // Required empty constructor (important if using Firebase later)
    public Booking() {
    }

    public Booking(String station, String location, String date, String time) {
        this.station = station;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    public String getStation() {
        return station;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }
}