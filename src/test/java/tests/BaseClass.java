package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import utils.ConfigFileReader;

import java.time.Duration;

public class BaseClass {

    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    static String URL;

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod
    public void setup(){
        ConfigFileReader read = new ConfigFileReader();
        URL = read.getURL();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("start-maximized");

        driver.set(new ChromeDriver(options));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        navigateToURL(URL);
    }

//    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    public void navigateToURL(String URL) {
        getDriver().get(URL);
        System.out.println(getDriver().getCurrentUrl() + " is opened");
    }

    public void waitForElementExplicitly(WebElement element) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void click(WebElement element) {
        waitForElementExplicitly(element);
        element.click();
    }

    public void enterText(WebElement element, String inputData) {
        waitForElementExplicitly(element);
        element.clear();
        element.sendKeys(inputData);
    }

    public void selectFromDropdown(WebElement element, String visibleText) {
        new Select(element).selectByVisibleText(visibleText);
    }

    public String getText(WebElement element) {
        try {
            waitForElementExplicitly(element);
            String text = element.getText();
            return text;
        } catch (Exception e) {
            System.out.println("Exception in getText(): " + e.getMessage());
            return "";
        }
    }
}