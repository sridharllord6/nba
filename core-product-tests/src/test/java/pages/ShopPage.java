package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ShopPage extends BasePage {
    
    @FindBy(xpath = "//div[contains(@class, 'product-card')]")
    private List<WebElement> productCards;
    
    @FindBy(xpath = "//button[contains(text(), 'Next')]")
    private WebElement nextButton;
    
    public List<JacketInfo> getAllJackets() {
        List<JacketInfo> jackets = new ArrayList<>();
        boolean hasNextPage = true;
        
        while (hasNextPage) {
            waitHelper.waitForSeconds(2); // Allow page to load
            
            List<WebElement> jacketElements = driver.findElements(
                By.xpath("//div[contains(@class, 'product') and contains(., 'Jacket')]")
            );
            
            for (WebElement jacket : jacketElements) {
                JacketInfo info = new JacketInfo();
                info.setTitle(jacket.findElement(By.xpath(".//h3")).getText());
                info.setPrice(jacket.findElement(By.xpath(".//span[@class='price']")).getText());
                
                try {
                    info.setTopSeller(jacket.findElement(
                        By.xpath(".//span[contains(text(), 'Top Seller')]")
                    ).getText());
                } catch (Exception e) {
                    info.setTopSeller("N/A");
                }
                
                jackets.add(info);
            }
            
            try {
                if (nextButton.isEnabled()) {
                    ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView(true);", nextButton
                    );
                    click(nextButton);
                } else {
                    hasNextPage = false;
                }
            } catch (Exception e) {
                hasNextPage = false;
            }
        }
        
        return jackets;
    }
    
    public static class JacketInfo {
        private String title;
        private String price;
        private String topSeller;
        
        // Getters and setters
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getPrice() { return price; }
        public void setPrice(String price) { this.price = price; }
        public String getTopSeller() { return topSeller; }
        public void setTopSeller(String topSeller) { this.topSeller = topSeller; }
        
        @Override
        public String toString() {
            return "Title: " + title + " | Price: " + price + " | Top Seller: " + topSeller;
        }
    }
}
