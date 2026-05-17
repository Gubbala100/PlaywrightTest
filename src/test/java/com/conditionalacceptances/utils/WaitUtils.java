package com.conditionalacceptances.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class WaitUtils {
    
    private WebDriver driver;
    
    public WaitUtils(WebDriver driver) {
        this.driver = driver;
    }
    
    /**
     * Wait for element to be visible
     */
    public WebElement waitForElementToBeVisible(String xpath, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.presenceOfElementLocated(
            new org.openqa.selenium.By.ByCssSelector(xpath)
        ));
    }
    
    /**
     * Wait for element to be clickable
     */
    public WebElement waitForElementToBeClickable(String xpath, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(
            new org.openqa.selenium.By.ByCssSelector(xpath)
        ));
    }
    
    /**
     * Wait for element to be present
     */
    public WebElement waitForElementPresence(String xpath, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.presenceOfElementLocated(
            new org.openqa.selenium.By.XPath(xpath)
        ));
    }
    
    /**
     * Wait for element to not be present
     */
    public boolean waitForElementToDisappear(String xpath, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(
            new org.openqa.selenium.By.XPath(xpath)
        ));
    }
    
    /**
     * Wait with fluent wait
     */
    public void fluentWait(long timeoutSeconds, long pollingSeconds) {
        try {
            Thread.sleep(timeoutSeconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
