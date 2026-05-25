package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void verifyJsAlertAccept() {
        try {
            AlertPage alert = new AlertPage(driver);

            alert.openAlertPage();
            alert.acceptJsAlert();

            Assert.assertEquals(alert.getResultText(), "You successfully clicked an alert");

        } catch (Exception e) {
            Assert.fail("JS Alert test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyJsConfirmDismiss() {
        try {
            AlertPage alert = new AlertPage(driver);

            alert.openAlertPage();
            alert.dismissJsConfirm();

            Assert.assertEquals(alert.getResultText(), "You clicked: Cancel");

        } catch (Exception e) {
            Assert.fail("JS Confirm test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyJsPromptText() {
        try {
            AlertPage alert = new AlertPage(driver);

            alert.openAlertPage();
            alert.enterTextInPrompt("Ragavi");

            Assert.assertEquals(alert.getResultText(), "You entered: Ragavi");

        } catch (Exception e) {
            Assert.fail("JS Prompt test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyResultChangesForDifferentAlerts() {
        try {
            AlertPage alert = new AlertPage(driver);

            alert.openAlertPage();

            alert.acceptJsAlert();
            String firstResult = alert.getResultText();

            alert.dismissJsConfirm();
            String secondResult = alert.getResultText();

            Assert.assertNotEquals(firstResult, secondResult,
                    "Result text did not change after different alert action");

        } catch (Exception e) {
            Assert.fail("Result change test failed: " + e.getMessage());
        }
    }
}