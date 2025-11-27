package pages;

import base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.interactions.Actions;

public class CoreProductHomePage extends BasePage {
    
    @FindBy(xpath = "//a[span[normalize-space()='Shop']][1]")
    private WebElement shopMenu;
    
    @FindBy(xpath = "//button[@aria-label='Primary Navigation']")
    private WebElement hamburgerMenu;
    
    @FindBy(xpath = "//a[contains(text(), 'New & Featured')]")
    private WebElement newFeaturedLink;
    
    public void navigateToShop() {
        Actions actions = new Actions(driver);
        actions.moveToElement(shopMenu).perform();
        waitHelper.waitForSeconds(1);
    }
    
    public void clickMensSection() {
        WebElement mensLink = driver.findElement(
            By.xpath("//a[contains(text(), \"Men's\")]")
        );
        click(mensLink);
    }
    
    public void hoverAndClickNewFeatures() {
        Actions actions = new Actions(driver);
        actions.moveToElement(hamburgerMenu).perform();
        waitHelper.waitForSeconds(1);
        click(newFeaturedLink);
    }
}
