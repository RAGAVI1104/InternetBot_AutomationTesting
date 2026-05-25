package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckboxPage extends BasePage {

    private By checkboxLink = By.linkText("Checkboxes");
    private By checkbox1 = By.xpath("(//input[@type='checkbox'])[1]");
    private By checkbox2 = By.xpath("(//input[@type='checkbox'])[2]");

    private By dropdownLink = By.linkText("Dropdown");
    private By dropdown = By.id("dropdown");

    public CheckboxPage(WebDriver driver) {
        super(driver);
    }

    public void openCheckboxPage() {
        clickElement(checkboxLink);
    }

    public void openDropdownPage() {
        clickElement(dropdownLink);
    }

    public void checkCheckbox1() {
        try {
            WebElement cb = waitForElement(checkbox1);
            if (!cb.isSelected()) {
                cb.click();
            }
        } catch (Exception e) {
            throw new RuntimeException("Checkbox 1 check failed: " + e.getMessage());
        }
    }

    public void uncheckCheckbox1() {
        try {
            WebElement cb = waitForElement(checkbox1);
            if (cb.isSelected()) {
                cb.click();
            }
        } catch (Exception e) {
            throw new RuntimeException("Checkbox 1 uncheck failed: " + e.getMessage());
        }
    }

    public boolean isCheckbox1Selected() {
        return waitForElement(checkbox1).isSelected();
    }

    public void toggleCheckbox2() {
        try {
            waitForElement(checkbox2).click();
        } catch (Exception e) {
            throw new RuntimeException("Checkbox 2 toggle failed: " + e.getMessage());
        }
    }

    public boolean isCheckbox2Selected() {
        return waitForElement(checkbox2).isSelected();
    }

    public void selectDropdownOption(String option) {
        selectByVisibleText(dropdown, option);
    }

    public String getSelectedDropdownOption() {
        return getSelectedDropdownText(dropdown);
    }

    public int getDropdownCount() {
        return getDropdownOptionsCount(dropdown);
    }
}