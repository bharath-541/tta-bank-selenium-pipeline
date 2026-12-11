package edu.stqa;

import org.openqa.selenium.WebDriver;

class DashboardPage extends BankPage {
    DashboardPage(WebDriver driver) { super(driver); }
    String balance() { return visible("balance-amount").getText(); }
    int transactionCount() { return driver.findElements(id("txn-row")).size(); }
    SendPage openSend() { click("qa-send"); return new SendPage(driver); }
    TransactionsPage openTransactions() { click("link-all-transactions"); return new TransactionsPage(driver); }
}
