package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "Features",
        glue  = {"StepDefinitions"},
        plugin = {"pretty","html:target/cucumber-reports.html","json:target/cucumber.json" }
)
public class TestRunner {
}
