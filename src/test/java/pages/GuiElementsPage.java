package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

public class GuiElementsPage {
    private final WebDriver driver;
    private final WaitUtils wait;
    private final Actions actions;

    public GuiElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, 15);
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    // LEFT SIDE / MAIN FORM ELEMENTS
    @FindBy(id = "name")
    private WebElement nameTextbox;

    @FindBy(id = "email")
    private WebElement emailTextbox;

    @FindBy(id = "phone")
    private WebElement phoneTextbox;

    @FindBy(id = "textarea")
    private WebElement addressTextbox;

    @FindBy(id = "male")
    private WebElement maleRadioButton;

    @FindBy(id = "female")
    private WebElement femaleRadioButton;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "colors")
    private WebElement colorsDropdown;

    @FindBy(id = "animals")
    private WebElement sortedListDropdown;

    @FindBy(id = "datepicker")
    private WebElement datePickerOne;

    @FindBy(id = "txtDate")
    private WebElement datePickerTwo;

    @FindBy(id = "start-date")
    private WebElement startDate;

    @FindBy(id = "end-date")
    private WebElement endDate;

    @FindBy(css = "button.submit-btn")
    private WebElement dateRangeSubmitButton;

    @FindBy(id = "singleFileInput")
    private WebElement singleFileInput;

    // RIGHT SIDE / ADVANCED ELEMENTS
    @FindBy(id = "alertBtn")
    private WebElement simpleAlertButton;

    @FindBy(id = "confirmBtn")
    private WebElement confirmAlertButton;

    @FindBy(id = "promptBtn")
    private WebElement promptAlertButton;

    @FindBy(css = "button.dropbtn")
    private WebElement mouseHoverButton;

    @FindBy(linkText = "Mobiles")
    private WebElement mobilesHoverLink;

    @FindBy(id = "field1")
    private WebElement fieldOne;

    @FindBy(id = "field2")
    private WebElement fieldTwo;

    @FindBy(css = "button[ondblclick='myFunction1()']")
    private WebElement copyTextButton;

    @FindBy(id = "draggable")
    private WebElement draggableElement;

    @FindBy(id = "droppable")
    private WebElement droppableElement;

    @FindBy(css = "#slider span")
    private WebElement sliderHandle;

    @FindBy(xpath = "//*[name()='svg']//*[name()='circle' or name()='rect' or name()='path']")
    private List<WebElement> svgClickableElements;

    @FindBy(xpath = "//a[text()='2']")
    private WebElement pageTwoButton;

    public void fillBasicTextFields(String name, String email, String phone, String address) {
        System.out.println("SECTION: Basic text fields");
        wait.slowType(nameTextbox, name, 80);
        wait.demoPause();
        wait.slowType(emailTextbox, email, 70);
        wait.demoPause();
        wait.slowType(phoneTextbox, phone, 70);
        wait.demoPause();
        wait.slowType(addressTextbox, address, 60);
        wait.longDemoPause();
    }

    public void selectGender(String gender) {
        System.out.println("SECTION: Gender radio button");
        if (gender.equalsIgnoreCase("male")) {
            wait.click(maleRadioButton);
        } else {
            wait.click(femaleRadioButton);
        }
        wait.longDemoPause();
    }

    public void selectDays(String... dayIds) {
        System.out.println("SECTION: Days checkboxes");
        for (String dayId : dayIds) {
            WebElement checkbox = driver.findElement(By.id(dayId.toLowerCase()));
            wait.scrollTo(checkbox);
            if (!checkbox.isSelected()) {
                checkbox.click();
            }
            wait.demoPause();
        }
    }

    public void selectDropdownValues(String country, String color, String animal) {
        System.out.println("SECTION: Country, Colors, Sorted List dropdowns");
        wait.scrollTo(countryDropdown);
        new Select(countryDropdown).selectByVisibleText(country);
        wait.demoPause();
        new Select(colorsDropdown).selectByVisibleText(color);
        wait.demoPause();
        new Select(sortedListDropdown).selectByVisibleText(animal);
        wait.longDemoPause();
    }

    public void fillDatePickers(String date1, String date2, String rangeStart, String rangeEnd) {
        System.out.println("SECTION: Date pickers");
        setValueByJavaScript(datePickerOne, date1);
        wait.demoPause();
        setValueByJavaScript(datePickerTwo, date2);
        wait.demoPause();
        setValueByJavaScript(startDate, rangeStart);
        wait.demoPause();
        setValueByJavaScript(endDate, rangeEnd);
        wait.demoPause();
        wait.click(dateRangeSubmitButton);
        wait.longDemoPause();
    }

    public void uploadSingleFile(Path filePath) {
        System.out.println("SECTION: Single file upload");
        wait.scrollTo(singleFileInput);
        singleFileInput.sendKeys(filePath.toAbsolutePath().toString());
        wait.longDemoPause();
    }

    public void readStaticWebTable() {
        System.out.println("SECTION: Static web table");
        try {
            WebElement firstBook = driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]/td[1]"));
            wait.scrollTo(firstBook);
            System.out.println("Static table first book: " + firstBook.getText());
            wait.longDemoPause();
        } catch (Exception e) {
            System.out.println("Static table skipped: locator not available on current page.");
        }
    }

    public void readDynamicWebTable() {
        System.out.println("SECTION: Dynamic web table");
        try {
            WebElement dynamicTable = driver.findElement(By.xpath("//*[contains(text(),'CPU load') or contains(text(),'Chrome') or contains(text(),'Firefox')]"));
            wait.scrollTo(dynamicTable);
            System.out.println("Dynamic table visible text: " + dynamicTable.getText());
            wait.longDemoPause();
        } catch (Exception e) {
            System.out.println("Dynamic table skipped: locator not available on current page.");
        }
    }

    public void handlePaginationWebTable() {
        System.out.println("SECTION: Pagination web table");
        try {
            wait.scrollTo(pageTwoButton);
            pageTwoButton.click();
            wait.longDemoPause();
            String record = getPaginationFirstRecord();
            System.out.println("Pagination page 2 first record: " + record);
        } catch (Exception e) {
            System.out.println("Pagination skipped: " + e.getClass().getSimpleName());
        }
    }

    public void handleAlertsNaturally(String promptText) {
        System.out.println("SECTION: Alerts and popups");
        wait.click(simpleAlertButton);
        wait.sleep(2000);
        acceptAlert();

        wait.click(confirmAlertButton);
        wait.sleep(2000);
        acceptAlert();

        wait.click(promptAlertButton);
        wait.sleep(2000);
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(promptText);
        wait.sleep(1000);
        alert.accept();
        wait.longDemoPause();
    }

    public void performMouseHoverOnly() {
        System.out.println("SECTION: Mouse hover");
        wait.scrollTo(mouseHoverButton);
        actions.moveToElement(mouseHoverButton)
                .pause(Duration.ofSeconds(2))
                .perform();
        System.out.println("Mobiles menu visible: " + isMobilesLinkDisplayedAfterHover());
        wait.longDemoPause();
    }

    public void performDoubleClickCopy(String text) {
        System.out.println("SECTION: Double click copy");
        wait.type(fieldOne, text);
        wait.demoPause();
        wait.scrollTo(copyTextButton);
        actions.doubleClick(copyTextButton).perform();
        wait.longDemoPause();
    }

    public void performDragAndDrop() {
        System.out.println("SECTION: Drag and drop");
        wait.scrollTo(draggableElement);
        actions.clickAndHold(draggableElement)
                .pause(Duration.ofMillis(500))
                .moveToElement(droppableElement)
                .pause(Duration.ofMillis(500))
                .release()
                .perform();
        wait.longDemoPause();
    }

    public void moveSliderNaturally() {
        System.out.println("SECTION: Slider");

        wait.scrollTo(sliderHandle);

        try {
            actions.clickAndHold(sliderHandle)
                    .moveByOffset(100, 0)
                    .release()
                    .perform();

            System.out.println("Slider moved successfully");

        } catch (Exception e) {
            System.out.println("Slider Error: " + e.getMessage());
            e.printStackTrace();
        }

        wait.longDemoPause();
    }
    public void clickSvgElementSafely() {
        System.out.println("SECTION: SVG elements");
        try {
            if (!svgClickableElements.isEmpty()) {
                WebElement element = svgClickableElements.get(0);
                wait.scrollTo(element);
                ((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {bubbles:true}));", element);
                System.out.println("SVG element clicked successfully");
            } else {
                System.out.println("SVG skipped: no clickable SVG child found.");
            }
            wait.longDemoPause();
        } catch (Exception e) {
            System.out.println("SVG skipped: " + e.getClass().getSimpleName());
        }
    }

    public void handleScrollingDropdownSafely(String itemText) {
        System.out.println("SECTION: Scrolling dropdown");
        try {
            WebElement combo = findFirstPresent(
                    By.id("comboBox"),
                    By.cssSelector("input[placeholder*='Select']"),
                    By.xpath("//*[contains(text(),'Scrolling DropDown')]/following::input[1]")
            );
            wait.scrollTo(combo);
            combo.click();
            wait.demoPause();

            WebElement item = findFirstPresent(
                    By.xpath("//*[normalize-space()='" + itemText + "']"),
                    By.xpath("//*[contains(normalize-space(),'" + itemText + "')]")
            );
            wait.scrollTo(item);
            item.click();
            System.out.println("Scrolling dropdown selected: " + itemText);
        } catch (Exception e) {
            System.out.println("Scrolling dropdown skipped: " + e.getClass().getSimpleName());
        }
        wait.longDemoPause();
    }

    public void clickFormSectionButtonsSafely() {
        System.out.println("SECTION: Form section buttons");
        try {
            List<WebElement> formButtons = driver.findElements(By.xpath("//h4[contains(text(),'Section')]/following::button[normalize-space()='Submit']"));
            int maxClicks = Math.min(formButtons.size(), 3);
            for (int i = 0; i < maxClicks; i++) {
                WebElement button = formButtons.get(i);
                wait.scrollTo(button);
                button.click();
                System.out.println("Clicked Form Section " + (i + 1) + " Submit button");
                wait.demoPause();
            }
        } catch (Exception e) {
            System.out.println("Form section skipped: " + e.getClass().getSimpleName());
        }
    }

    public void handleShadowDomSafely() {
        System.out.println("SECTION: Shadow DOM");
        try {
            WebElement shadowHost = findFirstPresent(By.cssSelector("#shadow_host"), By.cssSelector("#shadowHost"));
            wait.scrollTo(shadowHost);
            SearchContext shadowRoot = shadowHost.getShadowRoot();

            List<WebElement> inputs = shadowRoot.findElements(By.cssSelector("input[type='text'], input:not([type])"));
            if (!inputs.isEmpty()) {
                inputs.get(0).sendKeys("Shadow DOM Text");
                System.out.println("Shadow DOM text entered successfully");
            }

            List<WebElement> checkboxes = shadowRoot.findElements(By.cssSelector("input[type='checkbox']"));
            if (!checkboxes.isEmpty() && !checkboxes.get(0).isSelected()) {
                checkboxes.get(0).click();
                System.out.println("Shadow DOM checkbox selected successfully");
            }
            wait.longDemoPause();
        } catch (Exception e) {
            System.out.println("Shadow DOM skipped: " + e.getClass().getSimpleName());
        }
    }

    public String getNameValue() {
        return nameTextbox.getDomProperty("value");
    }

    public String getEmailValue() {
        return emailTextbox.getDomProperty("value");
    }

    public String getPhoneValue() {
        return phoneTextbox.getDomProperty("value");
    }

    public boolean isMaleSelected() {
        return maleRadioButton.isSelected();
    }

    public boolean isDaySelected(String dayId) {
        return driver.findElement(By.id(dayId.toLowerCase())).isSelected();
    }

    public String getSelectedCountry() {
        return new Select(countryDropdown).getFirstSelectedOption().getText();
    }

    public String getSelectedColor() {
        return new Select(colorsDropdown).getFirstSelectedOption().getText();
    }

    public String getSelectedAnimal() {
        return new Select(sortedListDropdown).getFirstSelectedOption().getText();
    }

    public boolean isMobilesLinkDisplayedAfterHover() {
        try {
            return mobilesHoverLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFieldTwoValue() {
        return fieldTwo.getDomProperty("value");
    }

    public String getDropText() {
        return droppableElement.getText();
    }

    public String getPaginationFirstRecord() {
        return driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr[1]/td[2]")).getText();
    }

    private void setValueByJavaScript(WebElement element, String value) {
        wait.scrollTo(element);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                element,
                value
        );
    }

    private void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    private WebElement findFirstPresent(By... locators) {
        for (By locator : locators) {
            try {
                WebElement element = driver.findElement(locator);
                if (element != null) {
                    return element;
                }
            } catch (NoSuchElementException ignored) {
            }
        }
        throw new NoSuchElementException("None of the fallback locators matched.");
    }
}
