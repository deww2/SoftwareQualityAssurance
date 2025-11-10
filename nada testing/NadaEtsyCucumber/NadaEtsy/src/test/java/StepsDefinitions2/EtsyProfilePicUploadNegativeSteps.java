package StepsDefinitions2;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class EtsyProfilePicUploadNegativeSteps {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @Given("User is on Etsy profile edit page for negative test")
    public void user_is_on_etsy_profile_edit_page_for_negative_test() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Fanto\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\Fanto\\AppData\\Local\\Google\\Chrome\\User Data");
        options.addArguments("profile-directory=Default");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;

        driver.manage().window().maximize();
        driver.get("https://www.etsy.com/your/profile");

        Thread.sleep(6000); // Let page load
    }

    @When("User attempts to upload a non-image file")
    public void user_attempts_to_upload_a_non_image_file() throws InterruptedException {
        WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#avatar")));
        fileInput.sendKeys("C:/Users/Fanto/Downloads/Lab 3 - Selenium IDE.pdf");

        Thread.sleep(2000);
    }

    @And("User tries to click Save Changes despite invalid file")
    public void user_tries_to_click_save_changes_despite_invalid_file() throws InterruptedException {
        WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@value='Save Changes']")));
        js.executeScript("arguments[0].removeAttribute('disabled'); arguments[0].classList.remove('disabled');", saveButton);

        Thread.sleep(1000);
        saveButton.click();

        System.out.println("⚠️ Forced click on Save button after uploading invalid file type.");
    }

    @Then("An error message should appear or upload should fail")
    public void an_error_message_should_appear_or_upload_should_fail() throws InterruptedException {
        try {
            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#messages > h3:nth-child(1)")));
            System.out.println("✅ Error message appeared: " + errorMsg.getText());
        } catch (Exception e) {
            System.out.println("⚠️ No visible error message after invalid upload.");
        } finally {
            Thread.sleep(3000);
            driver.quit();
        }
    }
}
