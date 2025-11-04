package test.java.features.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

// Este runner roda APENAS cenários com a tag @authentication
@RunWith(Cucumber.class)
@CucumberOptions(
        tags = "@authentication",
        plugin = {"json:target/cucumber/authentication.json"}
)
public class AuthenticationRunner {
    // (Classe vazia)
}