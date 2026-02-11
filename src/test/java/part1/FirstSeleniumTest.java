package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstSeleniumTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Initialize explicit wait (max 20 seconds)
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @AfterClass
    public void tearDown() {
//        if (driver != null) {
//            driver.quit();  // Always quit() to clean up fully
//        }
    }

    @Test
    public void testLoggingIntoApplication() {
        // Wait until username field is visible & interactable
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );
        username.sendKeys("Admin");

        // Password field
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
        );
        password.sendKeys("admin123");

        // Login button - better locator (tagName is fragile if multiple buttons exist)
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button.oxd-button--main"))
        );
        loginButton.click();

        // Wait for dashboard redirect (optional safety net)
        wait.until(ExpectedConditions.urlContains("/dashboard"));



        // Assert the <h6> title text
        String actualResult = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("h6"))
        ).getText();

        String expectedResult = "Dashboard";

        Assert.assertEquals(actualResult, expectedResult,
                "Login successful but dashboard title not as expected! Found: " + actualResult);




    }
}