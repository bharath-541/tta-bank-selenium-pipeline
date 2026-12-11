package edu.stqa;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BankFlowTest extends BaseTest {
    private static final String EMAIL = "priya.tester@ttabank.in";
    private static final String PASSWORD = "Test@1234";

    private DashboardPage login() {
        LoginPage page = new LoginPage(driver);
        page.open(baseUrl); page.signIn(EMAIL, PASSWORD);
        return page.awaitDashboard();
    }

    @Test(groups = "smoke")
    public void validDemoLoginShowsStartingBalance() {
        DashboardPage dashboard = login();
        Assert.assertEquals(dashboard.balance(), "₹50,000");
        Assert.assertEquals(dashboard.transactionCount(), 1);
    }

    @Test(groups = "smoke")
    public void invalidPasswordShowsError() {
        LoginPage page = new LoginPage(driver);
        page.open(baseUrl); page.signIn(EMAIL, "wrong-password");
        Assert.assertTrue(page.error().contains("Invalid email or password"));
        Assert.assertFalse(driver.getCurrentUrl().contains("/dashboard"));
    }

    @Test(groups = "smoke")
    public void dashboardRequiresSession() {
        driver.get(baseUrl + "dashboard.html");
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/tta-bank/"));
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='login-form']")).isDisplayed());
    }

    @Test(groups = "flow")
    public void transferUpdatesBalanceAndLedger() {
        SendPage send = login().openSend();
        send.reviewTransfer("500");
        Assert.assertEquals(send.reviewedAmount(), "₹500");
        send.confirm(); send.awaitBalance("₹49,500");
        driver.get(baseUrl + "dashboard.html");
        DashboardPage updated = new DashboardPage(driver);
        Assert.assertEquals(updated.balance(), "₹49,500");
        TransactionsPage ledger = updated.openTransactions();
        Assert.assertEquals(ledger.count(), 2);
        Assert.assertTrue(ledger.firstRow().contains("Aarav Sharma"));
        Assert.assertTrue(ledger.firstRow().contains("₹500"));
        ledger.filterType("debit");
        Assert.assertEquals(ledger.count(), 1);
        ledger.resetFilters();
        Assert.assertEquals(ledger.count(), 2);
    }

    @Test(groups = "responsive")
    public void mobileDashboardShowsBalanceAndMenu() {
        driver.manage().window().setSize(new Dimension(390, 844));
        DashboardPage dashboard = login();
        Assert.assertEquals(dashboard.balance(), "₹50,000");
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='bank-hamburger']")).isDisplayed());
    }
}
