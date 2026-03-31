package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void open() {
        driver.get("https://www.saucedemo.com/");
        wait.visible(username);
    }

    public void login(String user, String pass) {
        wait.visible(username).clear();
        driver.findElement(username).sendKeys(user);
        wait.visible(password).clear();
        driver.findElement(password).sendKeys(pass);
        wait.clickable(loginBtn).click();
    }

    public String getErrorMessage() {
        return wait.visible(errorMessage).getText();
    }
}
