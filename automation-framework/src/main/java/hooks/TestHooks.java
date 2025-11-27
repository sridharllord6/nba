package hooks;

import config.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class TestHooks {
private static final Logger log = LogManager.getLogger(TestHooks.class);
    
    @Before
    public void setUp(Scenario scenario) {
        log.info("========================================");
        log.info("Starting scenario: " + scenario.getName());
        log.info("========================================");
        DriverManager.getDriver();
    }
    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "failure_screenshot");
                log.error("Scenario FAILED: " + scenario.getName());
            } catch (Exception e) {
                log.error("Failed to capture screenshot: " + e.getMessage());
            }
        } else {
            log.info("Scenario PASSED: " + scenario.getName());
        }
        
        DriverManager.quitDriver();
        log.info("========================================\n");
    }
}
