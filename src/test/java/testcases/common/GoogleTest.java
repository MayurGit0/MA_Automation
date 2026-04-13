package testcases.common;

import org.testng.annotations.Test;
import base.BaseTest;

public class GoogleTest extends BaseTest {

    @Test
    public void testGoogleTitle() {
        String title = getDriver().getTitle();
        System.out.println(title);
    }
}