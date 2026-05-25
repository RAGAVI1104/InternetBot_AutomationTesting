package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicPage extends BasePage {

    private By dynamicLoadingLink = By.linkText("Dynamic Loading");
    private By example1Link = By.partialLinkText("Example 1");
    private By startButton = By.cssSelector("#start button");
    private By loadedText = By.cssSelector("#finish h4");

    private By disappearingElementsLink = By.linkText("Disappearing Elements");
    private By homeLink = By.linkText("Home");

    public DynamicPage(WebDriver driver) {
        super(driver);
    }

    public void openDynamicLoadingExample1() {
        clickElement(dynamicLoadingLink);
        clickElement(example1Link);
    }

    public void clickStart() {
        try {
            clickElement(startButton);
        } catch (Exception e) {
            throw new RuntimeException("Start button click failed: " + e.getMessage());
        }
    }

    public String getLoadedText() {
        return getText(loadedText);
    }

    public void openDisappearingElementsPage() {
        clickElement(disappearingElementsLink);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public boolean isHomeLinkDisplayed() {
        try {
            return waitForElement(homeLink).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}