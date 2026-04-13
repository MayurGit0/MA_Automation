package testcases.dashboard;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class MenuTest extends BaseTest {

    ConfigReader config = new ConfigReader();

    @Test(groups = {"sanity", "regression"})
    public void verifyAllMenuNavigation() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(
                config.getProperty("username"),
                config.getProperty("password")
        );

        DashboardPage dashboard = new DashboardPage(getDriver());

        dashboard.waitForLoaderToDisappear();

        String[] menus = {
                "Home",
                "PartnerHub",
                "Lead Hub",
                "Subscriber Management",
                "Revenue Management",
                "Support",
                "Core Services",
                "Inventory & Assets",
                "Audit & Compliance",
                "Administration",
                "Radius Management",
                "Login / Access",
                "Diameter"
        };

        for (String menu : menus) {

            System.out.println("Clicking menu: " + menu);

            dashboard.clickMenu(menu);

            Assert.assertTrue(
                    dashboard.isPageLoaded(menu.split(" ")[0]), // handle partial match
                    "Page not loaded for: " + menu
            );
        }
    }
}