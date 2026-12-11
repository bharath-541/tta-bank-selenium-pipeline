package edu.stqa;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    protected WebDriver driver;
    protected final String baseUrl = System.getProperty("site.url", "https://app.thetestingacademy.com/playwright/tta-bank/");

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1280,900");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser(ITestResult result) throws Exception {
        if (driver == null) return;
        try {
            if (!result.isSuccess()) {
                Path folder = Path.of("target", "screenshots");
                Files.createDirectories(folder);
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                Files.copy(screenshot.toPath(), folder.resolve(result.getMethod().getMethodName() + ".png"),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            driver.quit();
        }
    }
}
