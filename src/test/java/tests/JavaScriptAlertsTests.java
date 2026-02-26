package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import page.JSAlertsMainPage;

import static org.testng.Assert.assertEquals;

public class JavaScriptAlertsTests {

    private WebDriver driver;

    JSAlertsMainPage jsAlertsMainPage;

    @BeforeMethod
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        jsAlertsMainPage = new JSAlertsMainPage(driver);
        jsAlertsMainPage.navigateToPage();
    }

    @Test
    public void successfullyClicksOnAlertButton() {
        jsAlertsMainPage.clickTheAlertButton();
        driver.switchTo().alert().accept();

        assertEquals(jsAlertsMainPage.getMessage(), "You successfuly clicked an alert");
    }

    @AfterMethod
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}