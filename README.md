# SauceDemo Login Testing – Manual + Automation

A small end-to-end testing project covering both **manual test case design** and **Selenium automation** for the login functionality of [SauceDemo](https://www.saucedemo.com/), a public demo e-commerce site.

## 🎯 Objective
To demonstrate the QA workflow of designing manual test cases first, then automating the key positive and negative scenarios using Selenium WebDriver.

## 🛠️ Tools & Tech Used
- **Manual Testing:** Excel (Test Case Design – TestCase#,TestCase Description,Step No, Step Description, Test Data, Expected Results, Actual Results, Status, Test Priority, Test Scenario Ref)
- **Automation:** Java, Selenium WebDriver 3.141.59, ChromeDriver
- **IDE:** Eclipse
- **Concepts applied:** Locators (By.id), Explicit Waits (WebDriverWait + ExpectedConditions), Assertions

## 📋 What's Included
| File | Description |
|---|---|
| 'SauceDemo_Login_TestCases.xlsx' | 7 manual test cases covering valid login, locked-out user, invalid password, empty fields, and case sensitivity |
| 'LoginTest.java' | Automated Selenium test for valid login (positive scenario) |
| 'LoginTest_Negative.java' | Automated Selenium test for locked-out user login (negative scenario) |

## ✅ Test Scenarios Covered
1. Login with valid credentials → redirected to Products page
2. Login with locked-out user → correct error message shown
3. Login with invalid password → correct error message shown
4. Login with empty username/password fields
5. Case sensitivity check on username

## 🚀 How to Run the Automation Scripts
1. Install Java (JDK 8) and Eclipse
2. Download Selenium WebDriver 3.141.59 JARs and add to project Build Path
3. Download ChromeDriver matching your installed Chrome version, and set its path in the code
4. Open 'LoginTest.java' in Eclipse and run as a Java Application
5. Console output will show 'TEST PASS' or 'TEST FAIL' based on the assertion result

## 📌 Why This Project
Built as part of my QA/SDET interview preparation to practice the core testing workflow: designing test cases manually, then automating the most critical ones 

## 🔮 Next Steps
- Automate remaining manual test cases (empty fields, case sensitivity) using TestNG data providers
- Refactor into Page Object Model (POM) structure
- Add TestNG for structured test execution and reporting