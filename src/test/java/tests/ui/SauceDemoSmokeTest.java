package tests.ui;

import base.BaseUiTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.JsonDataReader;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class SauceDemoSmokeTest extends BaseUiTest {

    @DataProvider(name = "validUiUsers")
    public Iterator<Object[]> validUiUsers() {
        List<Map<String, Object>> users = JsonDataReader.readList("testdata/ui-valid-users.json");
        return users.stream().map(record -> new Object[]{record}).iterator();
    }

    @Test(dataProvider = "validUiUsers")
    public void validLoginShouldLandOnProductsPage(Map<String, Object> user) {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.login(user.get("username").toString(), user.get("password").toString());

        ProductsPage products = new ProductsPage(driver);
        Assert.assertEquals(products.getTitle(), "Products");
    }

    @Test
    public void addSingleItemShouldUpdateCartBadge() {
        Map<String, Object> user = JsonDataReader.readObject("testdata/ui-standard-user.json");

        LoginPage login = new LoginPage(driver);
        login.open();
        login.login(user.get("username").toString(), user.get("password").toString());

        ProductsPage products = new ProductsPage(driver);
        products.addBackpack();

        Assert.assertEquals(products.getCartBadgeCount(), "1");
    }

    @Test
    public void addTwoItemsShouldShowTwoInCart() {
        Map<String, Object> user = JsonDataReader.readObject("testdata/ui-standard-user.json");

        LoginPage login = new LoginPage(driver);
        login.open();
        login.login(user.get("username").toString(), user.get("password").toString());

        ProductsPage products = new ProductsPage(driver);
        products.addBackpack();
        products.addBikeLight();
        Assert.assertEquals(products.getCartBadgeCount(), "2");

        products.openCart();
        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.count(), 2);
    }

    @Test
    public void removeItemShouldClearCartBadge() {
        Map<String, Object> user = JsonDataReader.readObject("testdata/ui-standard-user.json");

        LoginPage login = new LoginPage(driver);
        login.open();
        login.login(user.get("username").toString(), user.get("password").toString());

        ProductsPage products = new ProductsPage(driver);
        products.addBackpack();
        Assert.assertTrue(products.isRemoveBackpackVisible());

        products.removeBackpack();
        Assert.assertEquals(products.getCartBadgeCount(), "0");
    }

    @Test
    public void checkoutFlowShouldCompleteSuccessfully() {
        Map<String, Object> user = JsonDataReader.readObject("testdata/ui-standard-user.json");
        Map<String, Object> checkout = JsonDataReader.readObject("testdata/ui-checkout-data.json");

        LoginPage login = new LoginPage(driver);
        login.open();
        login.login(user.get("username").toString(), user.get("password").toString());

        ProductsPage products = new ProductsPage(driver);
        products.addBackpack();
        products.openCart();

        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.count(), 1);
        cart.checkout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCustomerInfo(
                checkout.get("firstName").toString(),
                checkout.get("lastName").toString(),
                checkout.get("postalCode").toString()
        );
        checkoutPage.finish();

        Assert.assertEquals(checkoutPage.getCompleteMessage(), "Thank you for your order!");
    }

    @Test
    public void lockedOutUserShouldSeeErrorMessage() {
        Map<String, Object> user = JsonDataReader.readObject("testdata/ui-locked-user.json");

        LoginPage login = new LoginPage(driver);
        login.open();
        login.login(user.get("username").toString(), user.get("password").toString());

        Assert.assertTrue(login.getErrorMessage().contains("locked out"));
    }
}
