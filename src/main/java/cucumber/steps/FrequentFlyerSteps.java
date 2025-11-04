package main.java.cucumber.steps;

import main.java.cucumber.FrequentFlyer;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.assertj.core.api.Assertions.assertThat;

public class FrequentFlyerSteps {

    private FrequentFlyer member;

    @Given("^(.+) is a Frequent Flyer member$")
    public void a_Frequent_Flyer_member(String name) {
        member = FrequentFlyer.called(name);
    }

    @When("^(.+) earns (\\d+) points$")
    public void earns_points(String name, int points) {
        member.addPoints(points);
    }

    @Then("^(.+) should have a total of (\\d+) points$")
    public void should_have_total_points(String name, int expectedPoints) {
        assertThat(member.getPoints()).isEqualTo(expectedPoints);
    }
}
