package test.java.bank.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import main.java.bank.models.TestDatabase;
import test.java.bank.support.WebDriverManager;

public class Hooks {

    @Before("@end-to-end")
    public void initializeDatabase() {
        TestDatabase.clear();
    }


    @Before("@ui") // Use uma tag para cenários que usam o navegador
    public void startBrowser() {
        WebDriverManager.startDriver();
    }


    @After("@ui")
    public void closeBrowser() {
        WebDriverManager.closeDriver();
    }
}