package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import pojo.LoginData;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", retryAnalyzer = listeners.RetryAnalyzer.class)
    public void testLogin(LoginData data) {
        driver.get("https://example.com/login");
        LoginPage page = new LoginPage(driver);
        page.login(data.getUsername(), data.getPassword());
        Assert.assertTrue(page.isLoggedIn(), "Login failed for user: " + data.getUsername());
    }

    @DataProvider
    public Object[][] loginData() {
        return new Object[][] {
            { new LoginData("user1", "pass1") },
            { new LoginData("user2", "pass2") }
        };
    }
}