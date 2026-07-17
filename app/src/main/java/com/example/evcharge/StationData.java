package com.example.evcharge;

import java.util.ArrayList;
import java.util.List;

public class StationData {

    public static List<ChargingStation> getStations() {

        List<ChargingStation> list = new ArrayList<>();

        list.add(new ChargingStation(
                "MG Road EV Station",
                "MG Road, Bangalore",
                6,
                "CCS2",
                "180kW",
                "Car",
                12.9716,
                77.5946,
                21.99
        ));

        list.add(new ChargingStation(
                "Indiranagar Charging",
                "Indiranagar, Bangalore",
                4,
                "Type2",
                "22kW",
                "Car",
                12.9784,
                77.6408,
                18.50
        ));

        list.add(new ChargingStation(
                "Whitefield EV Hub",
                "Whitefield, Bangalore",
                8,
                "CCS2",
                "120kW",
                "Car",
                12.9698,
                77.7499,
                20.00
        ));

        return list;
    }
}