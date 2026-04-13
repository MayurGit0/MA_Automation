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

        dashboard.resetMenu();

        String[] menus = {
                "Home",
                "Partner Hub",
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

        StringBuilder failedMenus = new StringBuilder();

        for (String menu : menus) {

            try {
                System.out.println("Clicking menu: " + menu);

                dashboard.clickMenu(menu);

                // optional validation
                Assert.assertTrue(
                        dashboard.isPageLoaded(menu.split(" ")[0])
                );

                System.out.println("PASSED: " + menu);

            } catch (Exception e) {

                System.out.println("FAILED: " + menu);

                failedMenus.append(menu).append(", ");
            }
        }

        // 🔥 FINAL ASSERT
        if (failedMenus.length() > 0) {

            Assert.fail("Menus failed: " + failedMenus.toString());
        }
    }


}