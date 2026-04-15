import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class OrangeHRMTest {
    public static void main(String[] args) {
        // Setup Chrome Driver automatically
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            // Navigate to Login Page
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            // Identify elements using By.NAME (matching user project specifications)
            driver.findElement(By.name("username")).sendKeys("Admin");
            driver.findElement(By.name("password")).sendKeys("admin123");
            driver.findElement(By.tagName("button")).click();

            // Verify Dashboard Header
            WebElement header = driver.findElement(By.tagName("h6"));
            if (header.getText().equals("Dashboard")) {
                System.out.println("TEST PASSED: Login Successful.");
            } else {
                System.out.println("TEST FAILED: Header mismatch.");
            }

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}