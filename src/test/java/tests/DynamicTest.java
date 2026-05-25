package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicPage;

public class DynamicTest extends BaseTest {

    @Test
    public void verifyDynamicLoadingTextAppears() {
        try {
            DynamicPage dynamic = new DynamicPage(driver);

            dynamic.openDynamicLoadingExample1();
            dynamic.clickStart();

            Assert.assertEquals(dynamic.getLoadedText(), "Hello World!",
                    "Loaded text mismatch");

        } catch (Exception e) {
            Assert.fail("Dynamic loading test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyLoadedTextMessage() {
        try {
            DynamicPage dynamic = new DynamicPage(driver);

            dynamic.openDynamicLoadingExample1();
            dynamic.clickStart();

            String text = dynamic.getLoadedText();

            Assert.assertTrue(text.contains("Hello World"),
                    "Expected loaded message not displayed");

        } catch (Exception e) {
            Assert.fail("Loaded text verification failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyDisappearingElementAfterRefresh() {
        try {
            DynamicPage dynamic = new DynamicPage(driver);

            dynamic.openDisappearingElementsPage();
            dynamic.refreshPage();

            Assert.assertTrue(dynamic.isHomeLinkDisplayed(),
                    "Home link is not displayed after refresh");

        } catch (Exception e) {
            Assert.fail("Disappearing element refresh test failed: " + e.getMessage());
        }
    }
}