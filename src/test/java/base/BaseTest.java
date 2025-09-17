package base;

import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {
    public WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {
        driver = DriverFactory.initDriver(browser);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}