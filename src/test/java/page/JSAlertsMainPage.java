package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JSAlertsMainPage {

    private By alertButton = By.cssSelector("button[onclick='jsAlert()']");
    By result = By.id("result");

    private final WebDriver driver;

    public JSAlertsMainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToPage() {
        driver.manage().window().maximize();
        driver.navigate().to("https://theinternet.przyklady.javastart.pl/javascript_alerts");
    }

    public void clickTheAlertButton() {
        driver.findElement(alertButton).click();
    }

    public String getMessage() {
        return driver.findElement(result).getText();
    }
}