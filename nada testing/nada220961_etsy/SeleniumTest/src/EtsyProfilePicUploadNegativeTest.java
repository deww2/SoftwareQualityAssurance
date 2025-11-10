import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EtsyProfilePicUploadNegativeTest {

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

        try {
            //  Open profile edit page
            driver.get("https://www.etsy.com/your/profile");

            // Upload an img that is in invalid format
            WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#avatar")));
            fileInput.sendKeys("C:/Users/Fanto/Downloads/Lab 3 - Selenium IDE.pdf");

            // Wait a bit for any UI reaction
            Thread.sleep(2000);

            // Locate the Save Changes button
            WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@value='Save Changes']")));

            // click on save button
            js.executeScript("arguments[0].removeAttribute('disabled'); arguments[0].classList.remove('disabled');", saveButton);

            Thread.sleep(1000); // Allow DOM update

            // Click the save button 
            saveButton.click();

            System.out.println("⚠️ Forced click on Save button after uploading invalid file type.");

            //  check for error notification
            
            try {
                WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#messages > h3:nth-child(1)")));
                System.out.println("✅ Error message appeared: " + errorMsg.getText());
            } catch (Exception e) {
                System.out.println("⚠️ No visible error message after invalid upload.");
            }

        } catch (Exception e) {
            System.out.println("❌ Test encountered an error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
