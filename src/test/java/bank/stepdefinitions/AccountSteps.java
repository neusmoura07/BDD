package test.java.bank.stepdefinitions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import test.java.bank.pages.HomePage;
import test.java.bank.pages.RegistrationPage;
import test.java.bank.services.EmailService;
import test.java.bank.repositories.AccountRepository;
import test.java.bank.support.Persona;
import test.java.bank.domain.EmailMessage;

import static org.assertj.core.api.Assertions.assertThat;

public class AccountSteps {

    private Persona persona;
    private HomePage homePage = new HomePage();
    private RegistrationPage registrationPage = new RegistrationPage();
    private EmailService emailService = new EmailService();
    private AccountRepository accountRepository = new AccountRepository();

    @Given("(.*) is not a Frequent Flyer member")
    public void givenANonFrequentFlyerMember(String name) {
        // 1. Busca os dados da persona "Jane"
        persona = Persona.withName(name);

        // 2. Garante que ela não é membro (ex: limpando do BD)
        persona.setStatus("NonMember");

        // 3. Salva esse estado no banco de dados de teste
        persona.save();
    }

    @When("(.*) registers for a new account")
    public void whenAUserRegistersForANewAccount(String name) {
        homePage.opensFrequentFlyerSite();
        homePage.choosesToRegister();
        registrationPage.entersNameAndAddress(persona);
        registrationPage.submitsApplication();
    }

    @Then("(.*) should be sent a confirmation email with her account number")
    public void shouldBeSentConfirmationEmail(String name) {
        // Delega para um serviço técnico que sabe ler emails
        EmailMessage email = emailService.findEmailFor(persona.getEmail());

        // Verificações de negócio
        assertThat(email.getSubject()).isEqualTo("Welcome to Flying High!");
        assertThat(email.getBody()).contains("Your new account number is:");
    }

    @Then("(.*) should receive 500 bonus points")
    public void shouldReceiveBonusPoints(String name) {
        // Delega para um serviço que consulta o estado da aplicação
        Integer points = accountRepository.getPointsFor(persona.getEmail());

        // Verificação de negócio
        assertThat(points).isEqualTo(500);
    }
}