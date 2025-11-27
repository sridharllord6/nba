package steps;

import io.cucumber.java.en.*;
import pages.CoreProductHomePage;
import pages.ShopPage;
import config.ConfigReader;
import config.DriverManager;
import utils.AlertUtils;
import utils.CookieUtils;
import utils.FileUtils;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import java.util.List;
import java.util.stream.Collectors;

public class CoreProductSteps {
	protected WebDriver driver;
	private CoreProductHomePage homePage;
    private ShopPage shopPage;
    private List<ShopPage.JacketInfo> jackets;
    private String outputFilePath = "test-output/jackets.txt";
    
    @Given("I navigate to Warriors home page")
    public void navigateToHomePage() {
        String url = ConfigReader.getInstance().getProperty("cp.url");
        DriverManager.getDriver().get(url);
        AlertUtils.acceptAlertIfPresent(driver, 10);
        //CookieUtils.rejectCookies(driver, rejectCookies);
        homePage = new CoreProductHomePage();
    }
    
    @When("I go to Shop menu and select Men's")
    public void navigateToMensShop() {
        homePage.navigateToShop();
        homePage.clickMensSection();
        shopPage = new ShopPage();
    }
    
    @When("I find all Jackets from paginated pages")
    public void findAllJackets() {
        jackets = shopPage.getAllJackets();
        Assert.assertFalse(jackets.isEmpty(), "No jackets found");
    }
    
    @Then("I should store Jacket details to text file")
    public void storeJacketDetails() {
        List<String> lines = jackets.stream()
            .map(ShopPage.JacketInfo::toString)
            .collect(Collectors.toList());
        FileUtils.writeToFile(outputFilePath, lines);
    }
    
    @Then("Attach the file to report")
    public void attachFileToReport() {
        byte[] fileContent = FileUtils.readFileAsBytes(outputFilePath);
        // Cucumber will attach via hooks if scenario object is passed
    }
}
