package test.java.features.steps;

import org.jbehave.core.annotations.*;
import static org.assertj.core.api.Assertions.assertThat;

import main.java.bank.models.FrequentFlyerMember;
import main.java.bank.models.Trip;
import main.java.bank.models.TestDatabase;

public class FrequentFlyerSteps {

    private FrequentFlyerMember member;
    private Trip trip;
    private TestDatabase inTheTestDatabase = new TestDatabase();

    @Given("the flying distance between $departure and $destination is $distance km")
    public void defineTheFlyingDistanceForATrip(String departure, String destination, int distance) {
        inTheTestDatabase.theDistanceBetween(departure).and(destination).is(distance);
    }

    @When("I record a flight from $departure to $destination for $name")
    public void recordAFlight(String departure, String destination, String name) {
        member = inTheTestDatabase.getMember(name);
        trip = new Trip(departure, destination);
        trip.setDistance(distanceBetween(departure, destination));
        member.addFlight(trip);
    }

    @Then("$name should earn $points points")
    public void shouldEarnPoints(String name, int expectedPoints) {
        assertThat(member.getPointsFor(trip)).isEqualTo(expectedPoints);
    }

    private int distanceBetween(String departure, String destination) {
        return inTheTestDatabase
                .new DistanceBuilder(departure)
                .and(destination) != null ? 100 : 0; // apenas valor fictício para exemplo
    }
}
