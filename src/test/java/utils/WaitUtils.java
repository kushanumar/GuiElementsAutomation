package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver, int seconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public WebElement visible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement clickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void click(WebElement element) {
        scrollTo(element);
        clickable(element).click();
    }

    public void type(WebElement element, String value) {
        scrollTo(element);
        visible(element).clear();
        element.sendKeys(value);
    }

    public void slowType(WebElement element, String value, long keyDelayMs) {
        scrollTo(element);
        visible(element).clear();
        for (char c : value.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            sleep(keyDelayMs);
        }
    }

    public void scrollTo(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
                element
        );
        sleep(500);
    }

    public void demoPause() {
        sleep(1400);
    }

    public void longDemoPause() {
        sleep(2200);
    }

    public void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
