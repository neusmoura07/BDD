package test.java.bank.stepdefinitions;


import org.jbehave.core.annotations.Given;
import org.jbehave.core.annotations.Then;
import org.jbehave.core.annotations.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import main.java.bank.services.FlightStatusService;
import main.java.bank.domain.FlightStatus;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.is;

@WebAppConfiguration [cite: 283]
@ContextConfiguration("classpath:cucumber.xml") [cite: 284]
public class FlightStatusSteps {

    @Autowired
    private FlightStatusService flightStatusService; [cite: 285, 286]

    @Autowired
    private MockMvc mockMvc; [cite: 287, 288]

    private String flightId;
    private ResultActions resultActions; [cite: 290]

    @Given("^that flight (.*) has no reported delays$")
    public void no_reported_delays_for_flight(String flightId) throws Throwable {
        this.flightId = flightId; [cite: 298]
        flightStatusService.updateStatusForFlight(flightId)
                .to(FlightStatus.ON_TIME); [cite: 299, 300]
    }

    @When("^I check the flight status$")
    public void i_check_the_flight_status() throws Throwable {
        resultActions = mockMvc.perform(get("/flights/{flightId}", flightId)) [cite: 305, 306]
                             .andExpect(status().isOk()); [cite: 307]
    }

    @Then("^I should see that it is (.*)$")
    public void i_should_see_that_it_is(FlightStatus expectedStatus) throws Throwable {
        resultActions.andExpect(view().name("flightstatus")) [cite: 312]
                     .andExpect(model().attribute("flightId", is(flightId))) [cite: 312, 313]
                     .andExpect(model().attribute("flightStatus", is(expectedStatus.toString()))); [cite: 314]
    }

    @Then("^I should see its scheduled arrival time of (.*)$")
    public void expect_scheduled_arrival_time_of(String arrivalTime) throws Throwable {
        resultActions.andExpect(model().attribute("eta", is(arrivalTime))); [cite: 322, 323]
    }
}