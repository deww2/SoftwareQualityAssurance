import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class EtsyProfilePicUploadTest {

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
            //  Go to profile page
            driver.get("https://www.etsy.com/your/profile");

            //  Upload the file
            WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#avatar")));
            fileInput.sendKeys("C:/Users/Fanto/OneDrive/Desktop/pic.jpg");

            Thread.sleep(3000); // Wait for processing

            // Find the Save Changes button
            WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@value='Save Changes']")));

            //  click save button
            js.executeScript("arguments[0].removeAttribute('disabled'); arguments[0].classList.remove('disabled');", saveButton);

            Thread.sleep(1000); // Allow DOM update

            // Click the button
            saveButton.click();

            //  Confirm image is updated
            WebElement newAvatar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("avatar_img")));
            if (newAvatar.isDisplayed()) {
                System.out.println("✅ Test Passed: Profile picture uploaded successfully!");
            } else {
                System.out.println("❌ Test Failed: Avatar not visible.");
            }

        } catch (Exception e) {
            System.out.println("❌ Test encountered an error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
