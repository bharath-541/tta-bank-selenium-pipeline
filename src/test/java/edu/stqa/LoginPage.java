package edu.stqa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

class LoginPage extends BankPage {
    LoginPage(WebDriver driver) { super(driver); }
    void open(String url) { driver.get(url); visible("login-form"); }
    void signIn(String email, String password) {
        fill("login-email", email); fill("login-password", password); click("login-submit");
    }
    String error() { return visible("login-error").getText(); }
    DashboardPage awaitDashboard() {
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        return new DashboardPage(driver);
    }
}
