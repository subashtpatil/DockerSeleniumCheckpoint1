package tests;

import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() throws Exception {
        String gridUrl = System.getProperty("grid.url", "http://localhost:4444");
        ChromeOptions options = new ChromeOptions();
        driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @Test
    public void validLogin() {
        System.out.println("STEP 1: Open login page");
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("STEP 2: Enter credentials");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        System.out.println("STEP 3: Submit login");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        System.out.println("STEP 4: Verify login confirmation");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        boolean success = wait.until(d -> d.findElement(By.id("flash"))
                .getText().contains("You logged into a secure area!"));
        Assert.assertTrue(success, "Expected successful login confirmation");
        System.out.println("PASS: Login successful");
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (driver != null) driver.quit();
    }
}
