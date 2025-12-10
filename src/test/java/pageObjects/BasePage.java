package pageObjects;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected Logger logger;

    public BasePage(WebDriver driver) {
        this.driver = driver;

        // Initialise objects
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.actions = new Actions(driver);
        this.logger = LogManager.getLogger(this.getClass());

        PageFactory.initElements(driver, this);
    }

    // ---------------- Reusable Wait Methods ----------------
    public void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForPageToLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(30))
            .until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }

    // ------------------ Click Methods -----------------------
    public void click(WebElement element) {
        waitForClickable(element);
        element.click();
        logger.info("Clicked element: " + element);
    }

    public void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        logger.info("JS Click performed");
    }

    // ---------------- SendKeys -------------------------------
    public void type(WebElement element, String text) {
        waitForVisibility(element);
        element.clear();
        element.sendKeys(text);
        logger.info("Entered text: " + text);
    }

    // ---------------- DropDown Methods -----------------------
    public void selectByVisibleText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
        logger.info("Dropdown selected by text: " + text);
    }

    public void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
        logger.info("Dropdown selected by value: " + value);
    }

    public void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
        logger.info("Dropdown selected by index: " + index);
    }

    // ---------------- Checkbox Methods -----------------------
    public void check(WebElement element) {
        if (!element.isSelected()) element.click();
        logger.info("Checkbox checked");
    }

    public void uncheck(WebElement element) {
        if (element.isSelected()) element.click();
        logger.info("Checkbox unchecked");
    }

    // ---------------- Mouse Actions Methods -------------------
    public void hover(WebElement element) {
        actions.moveToElement(element).perform();
        logger.info("Hovered on element");
    }

    public void doubleClick(WebElement element) {
        actions.doubleClick(element).perform();
    }

    public void rightClick(WebElement element) {
        actions.contextClick(element).perform();
    }

    // ---------------- JavaScript Utilities --------------------
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollDown(int pixels) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0," + pixels + ");");
    }

    // ---------------- Navigation Methods ----------------------
    public void goBack() {
        driver.navigate().back();
    }

    public void refresh() {
        driver.navigate().refresh();
    }
}
