package test.java.features.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

// Este runner roda APENAS cenários com a tag @earning_points
@RunWith(Cucumber.class)
@CucumberOptions(
        tags = "@earning_points", // [cite: 2716]
        plugin = {"json:target/cucumber/earning_points.json"}
)
public class EarningPointsRunner {
    // (Classe vazia)
}