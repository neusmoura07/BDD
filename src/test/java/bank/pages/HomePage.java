package test.java.bank.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import test.java.bank.support.WebDriverManager;

public class HomePage {

    @FindBy(name = "email")
    private WebElement email;

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(id = "signin")
    private WebElement signin;

    @FindBy(css = "#welcome-message")
    private WebElement welcomeMessage;

    public HomePage() {
        // Pega o driver do nosso Gerenciador
        WebDriver driver = WebDriverManager.getDriver();

        // Inicializa TODOS os campos marcados com @FindBy acima
        PageFactory.initElements(driver, this);
    }

    public void opensFrequentFlyerSite() {
        // O método get() ainda é chamado diretamente no driver
        WebDriverManager.getDriver().get("http://localhost:8080");
    }

    public void login(String userEmail, String userPassword) {
        email.sendKeys(userEmail);
        password.sendKeys(userPassword);
        signin.click();
    }

    public String getWelcomeMessage() {
        // O método retorna um String, seguindo a regra de design do livro
        return welcomeMessage.getText();
    }
}