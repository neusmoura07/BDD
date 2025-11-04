package main.java.cucumber;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty", "html:target/cucumber-report"},
        features = "src/test/resources/features",
        glue = "com.bddinaction.chapter6.cucumber.steps"
)
public class CucumberTestSuite {
}
