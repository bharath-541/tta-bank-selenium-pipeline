package edu.stqa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

class TransactionsPage extends BankPage {
    TransactionsPage(WebDriver driver) { super(driver); }
    int count() { return Integer.parseInt(visible("tx-count").getText()); }
    String firstRow() { return visible("txn-row").getText(); }
    void filterType(String type) { new Select(visible("tx-type-filter")).selectByValue(type); }
    void resetFilters() { click("tx-reset-filters"); }
}
