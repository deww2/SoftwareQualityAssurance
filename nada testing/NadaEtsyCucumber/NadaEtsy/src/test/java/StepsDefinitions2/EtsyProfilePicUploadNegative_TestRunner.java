package StepsDefinitions2;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/profilePicUploadNegative/profilePicUploadNegative.feature",
    glue = {"StepsDefinitions2"},
    plugin = {"pretty", "html:target/CucumberReports.html"},
    monochrome = true
)
public class EtsyProfilePicUploadNegative_TestRunner {
}
