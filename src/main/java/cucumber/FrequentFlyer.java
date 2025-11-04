package main.java.cucumber;

public class FrequentFlyer {
    private final String name;
    private int points;

    private FrequentFlyer(String name) {
        this.name = name;
    }

    public static FrequentFlyer called(String name) {
        return new FrequentFlyer(name);
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public void addPoints(int points) {
        this.points += points;
    }
}
