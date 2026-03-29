# 🧪 Test Execution & Reporting Guide

This project uses **Cucumber-JVM** for BDD testing and **Allure Report** for visual analytics.

## 🚀 Quick Start

### 1. Run All Tests
Execute the following command to run all feature files and generate raw test results in `target/allure-results`:
```bash
mvn clean test
```

### 2. View Allure Report
After the tests complete, use the Maven plugin to generate and open the report in your default browser:
```bash
mvn allure:serve
```

Default HTML report in target/cucumber-html-report.html

### 3. static Allure Report
```bash
mvn allure:serve
```
static allure report - target\site\allure-maven-plugin


###  Scenarios Covered

Happy path flows - src/test/resources/features/HappyPathTests.feature
Negative and error scenarios - src/test/resources/features/NegativePostCreateObject.feature