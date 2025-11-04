package test.java.bank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import test.java.bank.support.FlightStatusClient;
import main.java.bank.domain.Flight;
import java.util.Collections;

public class FlightDetailsSteps {

    String flightNumber;
    Flight matchingFlight;

    @Given("^I need to know the details of flight number (.*)$")
    public void flight_number(String flightNumber) throws Throwable {
        [cite_start]this.flightNumber = flightNumber; [cite: 607, 608]
    }

    @When("^I request the details about this flight$")
    public void request_flight_details() throws Throwable {
        [cite_start]FlightStatusClient client = new FlightStatusClient(); [cite: 611]
        [cite_start]matchingFlight = client.findByFlightNumber(flightNumber); [cite: 611]
    }

    @Then("^I should receive the following:$")
    public void verify_details(DataTable flightDetails) throws Throwable {
        // O Cucumber usa o método diff para comparar a tabela com o objeto retornado
        [cite_start]flightDetails.diff(Collections.singletonList(matchingFlight)); [cite: 617]
    }
}