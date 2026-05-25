package base;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import utilities.ConfigReader;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getTimeout()));
    }

    public WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void clickElement(By locator) {
        try {
            waitForClickable(locator).click();
        } catch (Exception e) {
            throw new RuntimeException("Unable to click element: " + locator + " | " + e.getMessage());
        }
    }

    public void typeText(By locator, String text) {
        try {
            WebElement element = waitForElement(locator);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            throw new RuntimeException("Unable to type text in element: " + locator + " | " + e.getMessage());
        }
    }

    public String getText(By locator) {
        try {
            return waitForElement(locator).getText();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get text from element: " + locator);
        }
    }

    public void selectByVisibleText(By locator, String text) {
        try {
            Select select = new Select(waitForElement(locator));
            select.selectByVisibleText(text);
        } catch (Exception e) {
            throw new RuntimeException("Dropdown selection failed: " + e.getMessage());
        }
    }

    public String getSelectedDropdownText(By locator) {
        Select select = new Select(waitForElement(locator));
        return select.getFirstSelectedOption().getText();
    }

    public int getDropdownOptionsCount(By locator) {
        Select select = new Select(waitForElement(locator));
        return select.getOptions().size();
    }

    public Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    public void hoverOnElement(By locator) {
        try {
            Actions actions = new Actions(driver);
            actions.moveToElement(waitForElement(locator)).perform();
        } catch (Exception e) {
            throw new RuntimeException("Hover failed: " + e.getMessage());
        }
    }
}