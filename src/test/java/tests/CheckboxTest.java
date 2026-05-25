package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckboxPage;

public class CheckboxTest extends BaseTest {

    @Test
    public void verifyCheckbox1CheckAndUncheck() {
        try {
            CheckboxPage checkbox = new CheckboxPage(driver);

            checkbox.openCheckboxPage();

            checkbox.checkCheckbox1();
            Assert.assertTrue(checkbox.isCheckbox1Selected(),
                    "Checkbox 1 is not checked");

            checkbox.uncheckCheckbox1();
            Assert.assertFalse(checkbox.isCheckbox1Selected(),
                    "Checkbox 1 is not unchecked");

        } catch (Exception e) {
            Assert.fail("Checkbox 1 test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyCheckbox2Toggle() {
        try {
            CheckboxPage checkbox = new CheckboxPage(driver);

            checkbox.openCheckboxPage();

            boolean before = checkbox.isCheckbox2Selected();
            checkbox.toggleCheckbox2();
            boolean after = checkbox.isCheckbox2Selected();

            Assert.assertNotEquals(before, after,
                    "Checkbox 2 state did not change");

        } catch (Exception e) {
            Assert.fail("Checkbox 2 toggle test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyDropdownOptionsSelection() {
        try {
            CheckboxPage dropdown = new CheckboxPage(driver);

            dropdown.openDropdownPage();

            dropdown.selectDropdownOption("Option 1");
            Assert.assertEquals(dropdown.getSelectedDropdownOption(), "Option 1");

            dropdown.selectDropdownOption("Option 2");
            Assert.assertEquals(dropdown.getSelectedDropdownOption(), "Option 2");

        } catch (Exception e) {
            Assert.fail("Dropdown selection test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyDropdownOptionsCount() {
        try {
            CheckboxPage dropdown = new CheckboxPage(driver);

            dropdown.openDropdownPage();

            Assert.assertEquals(dropdown.getDropdownCount(), 3,
                    "Dropdown option count mismatch");

        } catch (Exception e) {
            Assert.fail("Dropdown count test failed: " + e.getMessage());
        }
    }
}