# nba
creating a maven project for an nba website automating different scenarios
Technology Stack
Programming Language: Java 11+
Build Tool: Maven 3.8+
Test Framework: TestNG 7.8
BDD Framework: Cucumber 7.14
Automation Tool: Selenium 4.15
Driver Management: WebDriverManager 5.6
Reporting: ExtentReports 5.1, Cucumber HTML Reports
Logging: Log4j2 2.21
Data Handling: Jackson (JSON), SnakeYAML

� Prerequisites
Required Software
1. Java Development Kit (JDK) 11 or higher
bash
 java -version
2. Apache Maven 3.8 or higher
3. Git (for cloning repository)
4. Chrome/Firefox Browser (latest version)
📦 Installation & Setup
Step 1: Clone Repository
Step 2: Install Dependencies
This command will:
Download all dependencies
Build all modules
Create the framework structure
Step 3: Configure Properties
Edit config.properties in each test module:
bash
 mvn -version
bash
 git --version
bash
git clone <repository-url>
cd nba-test-automation
bash
mvn clean install
properties
Step 4: Configure Test Data
Edit testdata.json in each module's test/resources:
🎮 Execution
Run All Tests
Run Specific Module
# Browser Configuration
browser=chrome
headless=false
# URLs
cp.url=https://www.nba.com/warriors
dp1.url=https://www.nba.com/sixers/
dp2.url=https://www.nba.com/bulls/
# Timeouts
implicit.wait=10
explicit.wait=20
json
{
 "expected_slide_titles": [
 "Season Tickets",
 "Single Game Tickets",
 "Group Tickets",
 "Premium Seating"
 ],
 "expected_slide_duration": 5
}
bash
mvn clean test
bash
# Core Product (Warriors)
mvn clean test -pl core-product-tests
# Derived Product 1 (Sixers)
mvn clean test -pl derived-product1-tests
# Derived Product 2 (Bulls)
mvn clean test -pl derived-product2-tests
Run with TestNG Suite
bash
mvn clean test -DsuiteXmlFile=testng.xml
Run Master Suite (All Products)
bash
mvn clean test -f master-testsuite.xml
Run Specific Test Cases by Tags
bash
# Run only Jackets test
mvn clean test -Dcucumber.filter.tags="@Jackets"
# Run only Footer test
mvn clean test -Dcucumber.filter.tags="@Footer"
# Run all Core Product tests
mvn clean test -Dcucumber.filter.tags="@CoreProduct"
Run with Different Browsers
bash
# Chrome
mvn clean test -Dbrowser=chrome
# Firefox
mvn clean test -Dbrowser=firefox
# Edge
mvn clean test -Dbrowser=edge
Run in Headless Mode
bash
mvn clean test -Dheadless=true
Parallel Execution
bash
# Run tests in parallel (4 threads)
mvn clean test -Dthreads=4 -Dparallel=methods
# Run different products in parallel
mvn clean test -f master-testsuite.xml -Dparallel=tests
📊 Reports
Report Locations
After test execution, reports are generated in:
test-output/
├── cucumber-reports.html # Cucumber HTML report
├── cucumber.json # Cucumber JSON report
├── extent-reports/
│ └── SparkReport.html # ExtentReports dashboard
├── logs/
│ └── automation.log # Execution logs
├── screenshots/ # Failure screenshots
├── jackets.txt # TC1 output file
├── footer-links.csv # TC4 output CSV
└── duplicate-links.txt # TC4 duplicates report
Viewing Reports
Cucumber Report:
bash
open test-output/cucumber-reports.html
Extent Report:
bash
open test-output/extent-reports/SparkReport.html
Logs:
bash
tail -f test-output/logs/automation.log

📄 License
This project is created for assessment purposes.
Version: 1.0
Last Updated: November 2024
Author: Sridhar K
