package testcases.login;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

/*
public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginSuccess() {

        ConfigReader config = new ConfigReader();
        LoginPage loginPage = new LoginPage(getDriver());

        // Perform login
        loginPage.login(
            config.getProperty("username"),
            config.getProperty("password")
        );

        // Validation

//        String message = loginPage.getSuccessMessage();
//        System.out.println(message);

//        Assert.assertTrue(message.contains("You logged into a secure area!"));
    }
}

 */


public class LoginTest extends BaseTest {

    ConfigReader config = new ConfigReader();

    // ================= SMOKE =================

    @Test(groups = {"smoke", "sanity"})
    public void verifyLoginWithValidCredentials() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(
                config.getProperty("username"),
                config.getProperty("password")
        );

        // ✅ Wait + check popup
        if (loginPage.isToastPresent()) {

            String summary = loginPage.getToastSummary();
            String detail  = loginPage.getToastDetail();

            System.out.println("Popup Found:");
            System.out.println(summary + " - " + detail);

            Assert.assertEquals(summary, "Success");

        } else {

            System.out.println("Popup not present");

            // optional validation
            String currentUrl = getDriver().getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);

            Assert.assertTrue(currentUrl.contains("dashbord"));
        }
    }

    // ================= SANITY =================

    @Test(groups = {"sanity"})
    public void verifyLoginPageTitle() {

        String title = getDriver().getTitle();

        Assert.assertTrue(title.contains("Savbill"));
    }

    @Test(groups = {"sanity"})
    public void verifyPasswordFieldIsMasked() {

        String type = getDriver()
                .findElement(By.id("signin-password"))
                .getAttribute("type");

        Assert.assertEquals(type, "password");
    }


    // ================= REGRESSION =================

    @Test(groups = {"regression"})
    public void verifyLoginWithInvalidUsername() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("wrongUser", config.getProperty("password"));

        String summary = loginPage.getToastSummary();
        String detail  = loginPage.getToastDetail();

        System.out.println(summary);
        System.out.println(detail);

        Assert.assertEquals(summary, "Failed!");
        Assert.assertTrue(detail.toLowerCase().contains("invalid"));
    }

    @Test(groups = {"regression"})
    public void verifyLoginWithInvalidPassword() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(config.getProperty("username"), "wrongPass");

        String summary = loginPage.getToastSummary();
        String detail  = loginPage.getToastDetail();

        System.out.println(summary);
        System.out.println(detail);

        Assert.assertEquals(summary, "Failed!");
        Assert.assertTrue(detail.toLowerCase().contains("try to login with correct credentials!"));
    }

    @Test(groups = {"regression"})
    public void verifyLoginWithInvalidCredentials() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("wrongUser", "wrongPass");

        String summary = loginPage.getToastSummary();
        String detail  = loginPage.getToastDetail();

        System.out.println(summary);
        System.out.println(detail);

        Assert.assertEquals(summary, "Failed!");
        Assert.assertTrue(detail.toLowerCase().contains("invalid"));
    }

    @Test(groups = {"regression"})
    public void verifyLoginWithEmptyUsername() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("", config.getProperty("password"));

        String error = loginPage.getUsernameError();

        Assert.assertTrue(error.toLowerCase().contains("required"));
    }

    @Test(groups = {"regression"})
    public void verifyLoginWithEmptyPassword() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(config.getProperty("username"), "");

        String error = loginPage.getPasswordError();

        Assert.assertTrue(error.toLowerCase().contains("required"));
    }

    @Test(groups = {"regression"})
    public void verifyLoginWithEmptyCredentials() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("", "");

        String usernameError = loginPage.getUsernameError();
        String passwordError = loginPage.getPasswordError();

        Assert.assertTrue(usernameError.toLowerCase().contains("required"));
        Assert.assertTrue(passwordError.toLowerCase().contains("required"));
    }
}