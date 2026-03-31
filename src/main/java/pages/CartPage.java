package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By items = By.className("cart_item");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public int count() {
        wait.visible(checkoutButton);
        return driver.findElements(items).size();
    }

    public void checkout() {
        wait.clickable(checkoutButton).click();
    }
}
