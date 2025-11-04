package test.java.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import test.java.bank.support.Persona;
import test.java.bank.support.WebDriverManager;

public class RegistrationPage {

    private WebDriver driver;

    // O Construtor pega o driver do nosso Gerenciador
    public RegistrationPage() {
        this.driver = WebDriverManager.getDriver();
    }

    /**
     * Este método preenche o formulário de registro.
     * Ele usa a Persona para obter os dados.
     */
    public void entersNameAndAddress(Persona persona) {

        driver.findElement(By.name("firstName")).sendKeys(persona.getFirstName());
        driver.findElement(By.name("lastName")).sendKeys(persona.getLastName());
        driver.findElement(By.name("email")).sendKeys(persona.getEmail());
        driver.findElement(By.name("password")).sendKeys(persona.getPassword());
        // ... e assim por diante para outros campos (ex: endereço, telefone) ...
    }

    /**
     * Este método clica no botão final de submissão do formulário.
     */
    public void submitsApplication() {
        // Exemplo de como achar um botão de "submit"
        driver.findElement(By.id("register-button")).click();

    }
}