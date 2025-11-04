package main.java.cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.PendingException;

public class DistanceSteps {

    @Given("^the (flying|travelling) distance between (.*) and (.*) is (\\d+) km$")
    public void define_flying_distance(String mode, String departure, String destination, int distance) {
        throw new PendingException("Not finished yet");
    }
}
