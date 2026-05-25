package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadPage extends BasePage {

    private By uploadLink = By.linkText("File Upload");
    private By fileInput = By.id("file-upload");
    private By uploadButton = By.id("file-submit");
    private By uploadedFileName = By.id("uploaded-files");
    private By pageHeading = By.tagName("h3");

    public UploadPage(WebDriver driver) {
        super(driver);
    }

    public void openUploadPage() {
        clickElement(uploadLink);
    }

    public boolean isUploadPageVisible() {
        try {
            return waitForElement(pageHeading).isDisplayed()
                    && waitForElement(fileInput).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void uploadFile(String filePath) {
        try {
            waitForElement(fileInput).sendKeys(filePath);
            clickElement(uploadButton);
        } catch (Exception e) {
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }
    }

    public String getUploadedFileName() {
        return getText(uploadedFileName);
    }
}