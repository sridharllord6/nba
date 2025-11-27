package utils;

import org.openqa.selenium.Alert;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertUtils {
	/**

     * Handles alert if present after hitting a URL

     * @param driver WebDriver instance

     * @param timeoutSeconds wait timeout for alert

     * @return true if alert was found and handled

     */

    public static boolean acceptAlertIfPresent(WebDriver driver, int timeoutSeconds) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            System.out.println("Alert found: " + alert.getText());

            alert.accept();

            return true;

        } catch (Exception e) {

            System.out.println("No alert present.");

            return false;

        }

    }



    public static boolean dismissAlertIfPresent(WebDriver driver, int timeoutSeconds) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            System.out.println("Alert found: " + alert.getText());

            alert.dismiss();

            return true;

        } catch (Exception e) {

            System.out.println("No alert present.");

            return false;

        }

    }
}
