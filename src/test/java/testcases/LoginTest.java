package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;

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

        String message = loginPage.getSuccessMessage();
        System.out.println(message);

        Assert.assertTrue(message.contains("You logged into a secure area!"));
    }
}