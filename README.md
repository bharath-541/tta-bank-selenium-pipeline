# TTA Bank Selenium testing pipeline

This project automates [TTA Bank](https://app.thetestingacademy.com/playwright/tta-bank/) using the stack recommended by the STQA case study sheet: Java 21, Maven, Selenium WebDriver 4, TestNG, and Page Object Model. TTA Bank was chosen because the originally assigned Applitools dashboard has placeholder banking controls. TTA Bank is a separate practice target, so obtain faculty acceptance before submitting it as case study 43.

## Pipeline

1. Maven compiles the Java test suite.
2. Selenium Manager starts headless Chrome with an isolated browser profile for each test.
3. TestNG runs smoke, flow, and responsive groups.
4. Assertions check login validation, session guard, balance, transfer confirmation, ledger update and filtering, and mobile layout.
5. Surefire writes reports to `target/surefire-reports/`. Failed tests save screenshots in `target/screenshots/`.
6. GitHub Actions runs `mvn clean test` on pushes and pull requests and uploads reports and screenshots.

## Run locally

Install JDK 21 or newer, Maven, and Chrome. Then:

```sh
mvn clean test
mvn clean test -Dtest.groups=smoke
mvn clean test -Dtest.groups=flow
```

The default command runs every group. To use another deployment, set `-Dsite.url=https://your-host/path/` (include the final `/`). Tests use the published demo account and each browser starts with clean local storage, so transfer tests do not alter another test's balance.

## Test matrix

| Test | Expected outcome | Group |
| --- | --- | --- |
| Valid demo login | Dashboard starts at ₹50,000 with one welcome transaction | smoke |
| Invalid password | Error appears; dashboard remains inaccessible | smoke |
| Direct dashboard URL | Redirects to login without a session | smoke |
| Send ₹500 | Confirmation shows ₹500; balance becomes ₹49,500; ledger adds debit; type filter works | flow |
| Mobile dashboard | Balance and menu render at 390 px width | responsive |

This is a browser-stored practice application, not a real banking service. The test suite checks the published practice flows, not financial security or backend persistence. The prior Applitools findings are retained in `SITE_REVIEW.md`.
