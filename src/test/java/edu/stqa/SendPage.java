package edu.stqa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

class SendPage extends BankPage {
    SendPage(WebDriver driver) { super(driver); }
    void reviewTransfer(String amount) {
        click("beneficiary-ben-101"); fill("send-amount", amount); click("send-submit"); visible("confirm-dialog");
    }
    String reviewedAmount() { return visible("confirm-amount").getText(); }
    void confirm() { click("confirm-send"); }
    void awaitBalance(String expected) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(id("topbar-balance"), expected));
    }
}
