import org.jbehave.core.annotations.Given;
import org.jbehave.core.annotations.Then;
import org.jbehave.core.annotations.When;

import java.time.LocalTime;
import java.util.List;

public class OptimalItinerarySteps {

    private List<LocalTime> proposedTrainTimes;

    @Given("Western line trains leave Parramatta at $trainTimes")
    public void givenTrainTimes(List<LocalTime> trainTimes) {
        // por enquanto vazio — ou apenas guardar os valores
    }

    @When("I want to travel from Parramatta to Town Hall at $departureTime")
    public void whenIRequestATrip(LocalTime departureTime) {
        // chamar o serviço (que ainda será criado)
    }

    @Then("I should be told to take the $expectedTrain train")
    public void thenIShouldBeToldToTake(LocalTime expectedTrain) {
        // validação com Assert ou AssertJ
    }
}

