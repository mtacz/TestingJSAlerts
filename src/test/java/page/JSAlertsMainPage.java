package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JSAlertsMainPage {

    private final By alertButton = By.cssSelector("button[onclick='jsAlert()']");
    private final By confirmButton = By.cssSelector("button[onclick='jsConfirm()']");
    private final By promptButton = By.cssSelector("button[onclick='jsPrompt()']");
    private final By result = By.id("result");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public JSAlertsMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    private void waitForAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
    }

    public JSAlertsMainPage navigateToPage() {
        driver.manage().window().maximize();
        driver.get("https://theinternet.przyklady.javastart.pl/javascript_alerts");
        return this;
    }

    public JSAlertsMainPage clickTheAlertButton() {
        driver.findElement(alertButton).click();
        return this;
    }

    public JSAlertsMainPage clickTheConfirmButton() {
        driver.findElement(confirmButton).click();
        return this;
    }

    public JSAlertsMainPage clickThePromptButton() {
        driver.findElement(promptButton).click();
        return this;
    }

    public String getMessage() {
        return driver.findElement(result).getText();
    }

    public JSAlertsMainPage clickOKButton() {
        waitForAlert();
        driver.switchTo().alert().accept();
        return this;
    }

    public JSAlertsMainPage clickCancelButton() {
        waitForAlert();
        driver.switchTo().alert().dismiss();
        return this;
    }

    public JSAlertsMainPage inputText(String text) {
        waitForAlert();
        driver.switchTo().alert().sendKeys(text);
        return this;
    }
}