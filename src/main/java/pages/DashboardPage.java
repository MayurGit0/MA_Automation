package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;

public class DashboardPage {

    WebDriver driver;
    WaitUtils wait;

    By dashboardHeader = By.xpath("//h1[contains(text(),'Dashboard')]");
    By loader = By.cssSelector(".ngx-spinner-overlay");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public boolean isDashboardVisible() {
        return wait.waitForElementVisible(dashboardHeader).isDisplayed();
    }

    public void clickMenu(String menuName) {

        // 🔥 FLEXIBLE LOCATOR (IMPORTANT CHANGE)
        By menu = By.xpath("//span[contains(@class,'hide-menu') and contains(text(),'" + menuName + "')]");

        waitForLoaderToDisappear();

        WebElement element = wait.waitForElementVisible(menu);

        try {
            element.click();
        } catch (Exception e) {

            System.out.println("JS Click used for: " + menuName);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }

        waitForLoaderToDisappear();
    }

    public boolean isPageLoaded(String pageName) {

        By header = By.xpath("//*[contains(text(),'" + pageName + "')]");
        return wait.waitForElementVisible(header).isDisplayed();
    }

    public void waitForLoaderToDisappear() {

        By loader = By.cssSelector(".ngx-spinner-overlay");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        } catch (Exception e) {
            System.out.println("Loader not found or already disappeared");
        }
    }
}