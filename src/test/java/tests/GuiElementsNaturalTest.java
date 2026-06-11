package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GuiElementsPage;

import java.nio.file.Path;
import java.nio.file.Paths;

public class GuiElementsNaturalTest extends BaseTest {

    @Test(description = "Fill left side first, then automate right side and advanced GUI elements naturally")
    public void automateGuiElementsInNaturalFlow() {
        GuiElementsPage page = new GuiElementsPage(driver);

        System.out.println("===== LEFT SIDE / MAIN FORM SECTIONS STARTED =====");

        page.fillBasicTextFields(
                "Kumar Shanu",
                "kumar.shanu@test.com",
                "0000000000",
                "Bokaro, Jharkhand, India"
        );

        page.selectGender("male");
        page.selectDays("sunday", "monday", "friday");
        page.selectDropdownValues("India", "Blue", "Lion");
        page.fillDatePickers("06/06/2026", "06/06/2026", "2026-06-01", "2026-06-06");

        Path uploadFile = Paths.get("src", "test", "resources", "testdata", "sample-upload.txt");
        page.uploadSingleFile(uploadFile);

        page.readStaticWebTable();
        page.readDynamicWebTable();
        page.handlePaginationWebTable();

        System.out.println("===== LEFT SIDE / MAIN FORM SECTIONS COMPLETED =====");
        pause(2500);

        System.out.println("===== RIGHT SIDE / ADVANCED SECTIONS STARTED =====");

        page.handleAlertsNaturally("Selenium Automation");
        page.performMouseHoverOnly();
        page.performDoubleClickCopy("Welcome To Selenium");
        page.performDragAndDrop();
        page.moveSliderNaturally();
        page.clickSvgElementSafely();
        page.handleScrollingDropdownSafely("Item 5");
        page.clickFormSectionButtonsSafely();
        page.handleShadowDomSafely();

        System.out.println("===== RIGHT SIDE / ADVANCED SECTIONS COMPLETED =====");

        Assert.assertEquals(page.getNameValue(), "Kumar Shanu");
        Assert.assertEquals(page.getEmailValue(), "kumar.shanu@test.com");
        Assert.assertEquals(page.getPhoneValue(), "9876543210");
        Assert.assertTrue(page.isMaleSelected(), "Male radio button should be selected");
        Assert.assertTrue(page.isDaySelected("sunday"), "Sunday checkbox should be selected");
        Assert.assertTrue(page.isDaySelected("monday"), "Monday checkbox should be selected");
        Assert.assertTrue(page.isDaySelected("friday"), "Friday checkbox should be selected");
        Assert.assertEquals(page.getSelectedCountry(), "India");
        Assert.assertEquals(page.getSelectedColor(), "Blue");
        Assert.assertEquals(page.getSelectedAnimal(), "Lion");
        Assert.assertEquals(page.getFieldTwoValue(), "Welcome To Selenium");
        Assert.assertEquals(page.getDropText(), "Dropped!");
    }
}
