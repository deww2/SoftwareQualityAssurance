package StepDefinitions;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/EtsyProfilePicUploadPos/EtsyProfilePicUploadPos.feature", 
    glue = {"StepDefinitions"},
    plugin = {"pretty","html:target/cucumber-reports/cucumber.html", "html:target/CucumberReports.html"},
    monochrome = true
)
public class EtsyProfilePicUpload_TestRunner {}
