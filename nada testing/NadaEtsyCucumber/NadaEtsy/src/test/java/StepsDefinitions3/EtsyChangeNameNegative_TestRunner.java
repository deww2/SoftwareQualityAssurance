package StepsDefinitions3;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/ChangeNameNegative/ChangeNameNegative.feature",
    glue = {"StepsDefinitions3"},
    plugin = {"pretty", "html:target/CucumberReports.html"},
    monochrome = true
)
public class EtsyChangeNameNegative_TestRunner {
}
