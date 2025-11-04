package main.java.bank.models;

import java.util.ArrayList;
import java.util.List;

public class FrequentFlyerMember {

    private String name;
    private int points;
    private List<Trip> trips = new ArrayList<>();

    public FrequentFlyerMember(String name) {
        this.name = name;
    }

    public void addFlight(Trip trip) {
        trips.add(trip);
        points += trip.getDistance();
    }

    public int getPointsFor(Trip trip) {
        return trip.getDistance();
    }

    public String getName() {
        return name;
    }

    public int getTotalPoints() {
        return points;
    }
}
