# Case study 43 site review

Target: https://demo.applitools.com/
Checked: 10 December 2026 (Asia/Kolkata)

## What works

- The login page and dashboard both respond with HTTP 200.
- The login form, financial overview, and recent transactions render.
- Six transaction rows and three balance cards are present in the page markup.

## Functional limits observed

| Check | Observed behavior | Evidence |
| --- | --- | --- |
| Empty login | Sign in is an `<a href="/app.html">` link; it does not validate username/password | Login page HTML and archived browser test result |
| Direct dashboard access | `/app.html` returns HTTP 200 without a session | Direct request and archived browser test result |
| Make Payment | The control links to `#`, with no payment form or destination | Dashboard HTML and archived browser test result |
| Other dashboard actions | Add Account, View Statement, Request Increase, and Pay Now also link to `#` | Dashboard HTML |

This site is usable for Selenium navigation, locator, table, and responsive practice. It does not provide functioning banking transactions or authentication. The assignment document proposes test *ideas*; it does not establish that every widget is implemented.

## Browser test results

On 10 December 2026, the earlier Applitools suite passed 4/4 smoke checks in headless Chrome. Its three expected-behavior checks failed: empty credentials reached the dashboard, direct dashboard access succeeded, and Make Payment did not open a workflow. That suite was replaced by the TTA Bank tests; this file preserves the findings, not runnable Applitools tests.

## Sites with richer practice flows

| Site | Use case | Assignment catalogue |
| --- | --- | --- |
| [TTA Bank](https://app.thetestingacademy.com/playwright/tta-bank/) | Demo login, transfers, QR payments, transaction table; browser-stored practice data | Not listed |
| [ParaBank](https://parabank.parasoft.com/parabank/index.htm) | Registration, account history, transfers, bill pay | Case 5 |
| [SQA Bank](https://sqatools.in/dummy-banking-website/) | Login, statements, transfers, bill payments, many controls with test IDs | Not listed |
| [Cypress Real World App](https://github.com/cypress-io/cypress-realworld-app) | Payment and transaction flows in a locally run app | Case 70 |

The three hosted alternatives returned HTTP 200 when checked. Their complete transaction workflows have not been independently exercised in this review. If the allocation must remain case 43, confirm a target change with faculty before submitting tests for another site.
