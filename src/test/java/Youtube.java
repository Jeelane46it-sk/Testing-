import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Youtube {

    public static void main(String[] args) throws InterruptedException {

        // Start Chrome
        System.out.println("Starting Chrome browser...");

        WebDriver driver = new ChromeDriver();

        // Open YouTube
        System.out.println("Opening YouTube...");

        driver.get("https://www.youtube.com/");

        // Maximize browser
        System.out.println("Maximizing browser...");

        driver.manage().window().maximize();

        // Wait for 5 seconds
        System.out.println("Waiting for 5 seconds...");

        Thread.sleep(5080);

        // Close browser
        System.out.println("Closing browser...");

        driver.quit();

        System.out.println("Test completed successfully!");
    }
}
