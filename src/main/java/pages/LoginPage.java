package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.cssSelector("button[type='submit']");
    By successMsg = By.id("flash");
    
    WaitUtils wait = new WaitUtils(driver);
    

    // Actions
    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
//      wait.waitForElementVisible(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
//      wait.waitForElementVisible(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
//      wait.waitForElementVisible(loginBtn).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMsg).getText();
    }

    // Combined method (best practice)
    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
}


