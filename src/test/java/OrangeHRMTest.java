import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class OrangeHRMTest {

    public static void main(String[] args) {

        // Open Chrome
        WebDriver driver = new ChromeDriver();

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Maximize browser
        driver.manage().window().maximize();

        // Open OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Enter username
        WebElement username = driver.findElement(
                By.name("username")
        );
        username.sendKeys("Admin");

        // Enter password
        WebElement password = driver.findElement(
                By.name("password")
        );
        password.sendKeys("admin123");

        // Click Login
        WebElement loginButton = driver.findElement(
                By.cssSelector("button[type='submit']")
        );
        loginButton.click();

        // Wait for page to load
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Verify dashboard
        WebElement dashboard = driver.findElement(
                By.xpath("//h6[text()='Dashboard']")
        );

        if (dashboard.isDisplayed()) {
            System.out.println("LOGIN TEST PASSED");
            System.out.println("Dashboard is displayed.");
        } else {
            System.out.println("LOGIN TEST FAILED");
        }

        // Keep browser open for 10 seconds
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close browser
        driver.quit();
    }
}