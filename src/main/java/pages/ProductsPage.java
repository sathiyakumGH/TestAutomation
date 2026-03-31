package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ProductsPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By title = By.className("title");
    private final By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By addBikeLightButton = By.id("add-to-cart-sauce-labs-bike-light");
    private final By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public String getTitle() {
        return wait.visible(title).getText();
    }

    public void addBackpack() {
        wait.clickable(addBackpackButton).click();
    }

    public void addBikeLight() {
        wait.clickable(addBikeLightButton).click();
    }

    public void removeBackpack() {
        wait.clickable(removeBackpackButton).click();
    }

    public boolean isRemoveBackpackVisible() {
        return !driver.findElements(removeBackpackButton).isEmpty();
    }

    public String getCartBadgeCount() {
        if (driver.findElements(cartBadge).isEmpty()) {
            return "0";
        }
        return wait.visible(cartBadge).getText();
    }

    public void openCart() {
        wait.clickable(cartLink).click();
    }
}
