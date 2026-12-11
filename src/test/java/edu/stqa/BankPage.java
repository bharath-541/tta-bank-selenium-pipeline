package edu.stqa;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

abstract class BankPage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    BankPage(WebDriver driver) { this.driver = driver; wait = new WebDriverWait(driver, Duration.ofSeconds(12)); }
    protected By id(String name) { return By.cssSelector("[data-testid='" + name + "']"); }
    protected WebElement visible(String name) { return wait.until(ExpectedConditions.visibilityOfElementLocated(id(name))); }
    protected void click(String name) { wait.until(ExpectedConditions.elementToBeClickable(id(name))).click(); }
    protected void fill(String name, String value) { WebElement el = visible(name); el.clear(); el.sendKeys(value); }
}
