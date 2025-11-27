package base;

import config.ConfigReader;
import config.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import utils.WaitHelper;

public class BasePage {
	protected WebDriver driver;
    protected WaitHelper waitHelper;
    
    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.waitHelper = new WaitHelper(driver);
        int timeout = ConfigReader.getInstance().getExplicitWait();
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, timeout), this);
    }
    
    protected void click(WebElement element) {
        waitHelper.waitForElementToBeClickable(element);
        element.click();
    }
    
    protected void type(WebElement element, String text) {
        waitHelper.waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }
    
    protected String getText(WebElement element) {
        waitHelper.waitForElementToBeVisible(element);
        return element.getText();
    }
}
