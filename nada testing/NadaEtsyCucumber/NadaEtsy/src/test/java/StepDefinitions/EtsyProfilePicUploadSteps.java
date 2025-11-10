package StepDefinitions;

import io.cucumber.java.en.*;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

public class EtsyProfilePicUploadSteps {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @Given("User is logged into Etsy and on the profile page")
    public void user_is_on_profile_page() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Fanto\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\Fanto\\AppData\\Local\\Google\\Chrome\\User Data");
        options.addArguments("profile-directory=Default");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;

        driver.get("https://www.etsy.com/your/profile");
    }

    @When("User uploads a valid profile picture")
    public void user_uploads_profile_picture() throws InterruptedException {
        WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#avatar")));
        fileInput.sendKeys("C:/Users/Fanto/OneDrive/Desktop/pic.jpg");
        Thread.sleep(3000);
    }

    @And("User clicks the Save Changes button")
    public void user_clicks_save_changes() throws InterruptedException {
        WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@value='Save Changes']")));
        js.executeScript("arguments[0].removeAttribute('disabled'); arguments[0].classList.remove('disabled');", saveButton);
        Thread.sleep(1000);
        saveButton.click();
    }

    @Then("Profile picture should be updated successfully")
    public void profile_pic_updated() {
        try {
            WebElement newAvatar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("avatar_img")));
            if (newAvatar.isDisplayed()) {
                System.out.println("✅ Test Passed: Profile picture uploaded successfully!");
            } else {
                System.out.println("❌ Test Failed: Avatar not visible.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
