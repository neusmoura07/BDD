package test.java.features;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/resources/features",
        glue = "net.serenitybdd.tutorials.features.steps",
        plugin = {"pretty"}
)
public class CucumberTestSuite {
}

