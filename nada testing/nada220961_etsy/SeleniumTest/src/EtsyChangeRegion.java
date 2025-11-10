import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class EtsyChangeRegion {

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

        try {
            // Open Etsy account page
            driver.get("https://www.etsy.com/your/account");

            // Wait for the region dropdown and click it
            WebElement countryDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#locale-select-region_code")));
            countryDropdown.click();

            // Wait for all options in the dropdown to be dispalyed 
            List<WebElement> optionsList = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//select[@id='locale-select-region_code']/option")));

            // Look for Canada and select it
            boolean canadaFound = false;
            for (WebElement option : optionsList) {
                if (option.getText().equals("Canada")) {
                    option.click();
                    canadaFound = true;
                    System.out.println("✅ Selected 'Canada' region.");
                    break;
                }
            }

            if (!canadaFound) {
                System.out.println("❌ Could not find 'Canada' in the dropdown.");
                return;
            }

            //  Click the "Save Settings" button
            WebElement saveSettingsButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(text(),'Save Settings')]")));
            saveSettingsButton.click();

            //  Wait for confirmation 
            WebElement updatedRegion = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='locale-select-region_code']/option[@selected='selected']")));
            if (updatedRegion.isDisplayed()) {
                System.out.println("✅ Region successfully changed to Canada.");
            } else {
                System.out.println("⚠️ Could not verify if the region was changed to Canada.");
            }

        } catch (Exception e) {
            System.out.println("❌ Test encountered an error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
