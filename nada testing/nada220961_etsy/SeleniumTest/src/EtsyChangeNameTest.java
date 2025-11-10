import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EtsyChangeNameTest {

    public static void main(String[] args) {
        // Path to ChromeDriver
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Fanto\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Setup Chrome to use logged-in session
        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\Fanto\\AppData\\Local\\Google\\Chrome\\User Data");
        options.addArguments("profile-directory=Default");
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();

        String newName = "Test User"; // The new name you want to set

        try {
            // Open Etsy account page
            driver.get("https://www.etsy.com/your/account");

            // Click on the Edit public profile button
            WebElement editProfileButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".wt-btn--secondary")));
            editProfileButton.click();

            // click edit name
            WebElement changeOrRemoveNameLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".request-name-change")));
            changeOrRemoveNameLink.click();

            //  Wait for the name input field and remove value
            WebElement nameInputField = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#new-first-name")));
            nameInputField.clear();

            // Enter the new name that is valid
            nameInputField.sendKeys(newName);

            //  Click the "Save Changes" button
            WebElement saveChangesButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#overlay-save > span:nth-child(1) > input:nth-child(1)")));
            saveChangesButton.click();

            // Wait for confirmation 
            WebElement updatedNameElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#full-name" + newName + "']")));
            if (updatedNameElement.isDisplayed()) {
                System.out.println("✅ Name successfully changed to: " + newName);
            } else {
                System.out.println("⚠️ Could not verify if the name was changed.");
            }

        } catch (Exception e) {
            System.out.println("❌ Test encountered an error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}