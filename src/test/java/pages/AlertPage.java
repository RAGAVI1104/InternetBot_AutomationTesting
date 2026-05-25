package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    private By jsAlertLink = By.linkText("JavaScript Alerts");
    private By alertButton = By.xpath("//button[text()='Click for JS Alert']");
    private By confirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    private By promptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private By resultText = By.id("result");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void openAlertPage() {
        clickElement(jsAlertLink);
    }

    public void acceptJsAlert() {
        try {
            clickElement(alertButton);
            waitForAlert().accept();
        } catch (Exception e) {
            throw new RuntimeException("JS Alert accept failed: " + e.getMessage());
        }
    }

    public void dismissJsConfirm() {
        try {
            clickElement(confirmButton);
            waitForAlert().dismiss();
        } catch (Exception e) {
            throw new RuntimeException("JS Confirm dismiss failed: " + e.getMessage());
        }
    }

    public void enterTextInPrompt(String text) {
        try {
            clickElement(promptButton);
            Alert alert = waitForAlert();
            alert.sendKeys(text);
            alert.accept();
        } catch (Exception e) {
            throw new RuntimeException("JS Prompt failed: " + e.getMessage());
        }
    }

    public String getResultText() {
        return getText(resultText);
    }
}