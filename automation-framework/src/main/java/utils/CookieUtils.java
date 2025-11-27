package utils;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

public class CookieUtils {
	/**

     * Accepts cookie banner if present

     */

    public static boolean acceptCookies(WebDriver driver, By acceptButtonLocator) {

        try {

            WebElement acceptBtn = driver.findElement(acceptButtonLocator);

            if (acceptBtn.isDisplayed()) {

                acceptBtn.click();

                System.out.println("Cookies accepted.");

                return true;

            }

        } catch (Exception e) {

            System.out.println("Accept cookie button not found.");

        }

        return false;

    }



    /**

     * Rejects cookie banner if present

     */

    public static boolean rejectCookies(WebDriver driver, By rejectButtonLocator) {

        try {

            WebElement rejectBtn = driver.findElement(rejectButtonLocator);

            if (rejectBtn.isDisplayed()) {

                rejectBtn.click();

                System.out.println("Cookies rejected.");

                return true;

            }

        } catch (Exception e) {

            System.out.println("Reject cookie button not found.");

        }

        return false;

    }



    /**

     * Opens cookie settings → saves preferences

     */

    public static boolean openSettingsAndSave(WebDriver driver, By settingsLocator, By saveButtonLocator) {

        try {

            driver.findElement(settingsLocator).click();

            driver.findElement(saveButtonLocator).click();

            System.out.println("Cookie settings saved.");

            return true;

        } catch (Exception e) {

            System.out.println("Cookie settings flow not available.");

            return false;

        }

    }
}
