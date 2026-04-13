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
    By menuToggle = By.xpath("//button//span[contains(@class,'mat-mdc-button-touch-target')]");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public boolean isDashboardVisible() {
        return wait.waitForElementVisible(dashboardHeader).isDisplayed();
    }

    public void clickMenu(String menuName) {

        // 🔥 PURE TEXT BASED (NO CLASS DEPENDENCY)
        By menu = By.xpath("//span[normalize-space()='" + menuName + "']");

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

    public void toggleMenu() {

        waitForLoaderToDisappear();

        WebElement toggle = wait.waitForElementVisible(menuToggle);

        try {
            toggle.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
        }
    }

    public void resetMenu() {

        System.out.println("Resetting menu (close → open)");

        toggleMenu(); // close
        toggleMenu(); // open
    }
}