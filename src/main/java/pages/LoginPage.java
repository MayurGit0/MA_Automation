package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WaitUtils wait;
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Locators
    By username = By.id("signin-email");
    By password = By.id("signin-password");
    By loginBtn = By.cssSelector("button[type='submit']");
    By toastSummary = By.cssSelector(".toast-title");
    By toastDetail  = By.cssSelector(".toast-message");
    By usernameError = By.xpath("//div[contains(text(),'Username is required')]");
    By passwordError = By.xpath("//div[contains(text(),'Password is required')]");


    public boolean isToastPresent() {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".p-toast-summary")
            ));
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // Actions
    public void enterUsername(String user) {
//        driver.findElement(username).sendKeys(user);
      wait.waitForElementVisible(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
//        driver.findElement(password).sendKeys(pass);
      wait.waitForElementVisible(password).sendKeys(pass);
    }

    public void clickLogin() {
//        driver.findElement(loginBtn).click();
      wait.waitForElementVisible(loginBtn).click();
    }

    public String getToastSummary() {
        return wait.waitForElementVisible(toastSummary).getText();
    }

    public String getToastDetail() {
        return wait.waitForElementVisible(toastDetail).getText();
    }

    public String getUsernameError() {
        return wait.waitForElementVisible(usernameError).getText();
    }

    public String getPasswordError() {
        return wait.waitForElementVisible(passwordError).getText();
    }
    // Combined method (best practice)
    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
}


