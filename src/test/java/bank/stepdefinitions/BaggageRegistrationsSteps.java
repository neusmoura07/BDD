package test.java.bank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import main.java.bank.services.RegistrationService;
import main.java.bank.domain.BaggageRegistration;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public class BaggageRegistrationSteps {

    String message;
    BaggageRegistration baggageRegistration;
    RegistrationService service;

    @Given("^a baggage registration message: $")
    public void a_baggage_registration_message(String messageText) throws Throwable {
        this.message = messageText;
    }

    @When("^the baggage registration is processed$")
    public void the_baggage_registration_is_processed() throws Throwable {
        service = new RegistrationService();
        baggageRegistration = service.registerBaggage(message);
    }

    @Then("^the registration details should be:$")
    public void registration_details_should_be(List<BaggageRegistration> expectedDetails) throws Throwable {
        // O Cucumber converte a tabela do Gherkin para uma Lista de objetos
        BaggageRegistration expected = expectedDetails.get(0);

        // Usando AssertJ (que já configuramos) para a verificação
        assertThat(baggageRegistration).isEqualTo(expected);
    }
}