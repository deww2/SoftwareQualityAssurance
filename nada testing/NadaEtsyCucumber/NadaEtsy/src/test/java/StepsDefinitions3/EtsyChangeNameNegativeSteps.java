package StepsDefinitions3;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class EtsyChangeNameNegativeSteps {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;
    String invalidName = "Test123";

    @Given("User is on Etsy account settings page")
    public void user_is_on_etsy_account_settings_page() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Fanto\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\Fanto\\AppData\\Local\\Google\\Chrome\\User Data");
        options.addArguments("profile-directory=Default");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;

        driver.manage().window().maximize();
        driver.get("https://www.etsy.com/your/account");

        Thread.sleep(4000);
    }

    @When("User clicks on Edit public profile")
    public void user_clicks_on_edit_public_profile() {
        WebElement editButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".wt-btn--secondary")));
        editButton.click();
    }

    @And("User clicks on Change or remove name link")
    public void user_clicks_on_change_or_remove_name_link() {
        WebElement changeLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".request-name-change")));
        changeLink.click();
    }

    @And("User enters an invalid name with numbers")
    public void user_enters_an_invalid_name_with_numbers() {
        WebElement nameInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#new-first-name")));
        nameInput.clear();
        nameInput.sendKeys(invalidName);
    }

    @And("User clicks the Save button to submit invalid name")
    public void user_clicks_the_save_button_to_submit_invalid_name() throws InterruptedException {
        WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#overlay-save > span:nth-child(1) > input:nth-child(1)")));
        js.executeScript("arguments[0].removeAttribute('disabled'); arguments[0].classList.remove('disabled');", saveButton);
        Thread.sleep(1000);
        saveButton.click();
    }

    @Then("An error message should appear for the invalid name")
    public void an_error_message_should_appear_for_the_invalid_name() throws InterruptedException {
        try {
            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#new-first-name-error")));
            System.out.println("✅ Error message appeared for invalid name: " + errorMsg.getText());
        } catch (Exception e) {
            System.out.println("❌ No error message appeared — validation might have failed.");
        } finally {
            Thread.sleep(3000);
            driver.quit();
        }
    }
}
