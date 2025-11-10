import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EtsyChangeNameNegativeTest {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Fanto\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\Fanto\\AppData\\Local\\Google\\Chrome\\User Data");
        options.addArguments("profile-directory=Default");
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.manage().window().maximize();

        String invalidName = "Test123"; // Invalid name with numbers

        try {
            //  Go to logged in Etsy account settings
            driver.get("https://www.etsy.com/your/account");

            // Click on the Edit public profile button
            WebElement editProfileButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".wt-btn--secondary")));
            editProfileButton.click();

            // Click the edit name 
            WebElement changeOrRemoveNameLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".request-name-change")));
            changeOrRemoveNameLink.click();

            // Wait for input and enter invalid name that contains numbers 
            WebElement nameInputField = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#new-first-name")));
            nameInputField.clear();
            nameInputField.sendKeys(invalidName);

            // click save button
            WebElement saveChangesButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#overlay-save > span:nth-child(1) > input:nth-child(1)")));

            //  enable Save button 
            js.executeScript("arguments[0].removeAttribute('disabled'); arguments[0].classList.remove('disabled');", saveChangesButton);

            Thread.sleep(1000); // Wait briefly for DOM update

            // Click the Save button
            saveChangesButton.click();

            // 8. Wait and check for error message 
            try {
                WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#new-first-name-error")));
                System.out.println("✅ Error message appeared for invalid name: " + errorMsg.getText());
            } catch (Exception e) {
                System.out.println("❌ No error message appeared — validation might have failed.");
            }

        } catch (Exception e) {
            System.out.println("❌ Test encountered an error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
