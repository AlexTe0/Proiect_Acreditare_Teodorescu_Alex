package proiect.acreditare.steps.serenity;

import net.thucydides.core.annotations.Step;
import org.junit.Assert;

public class CartSteps extends BaseSteps {

    @Step
    public void goToProductsPage() {
        productsPage.clickProductsButton();
    }

    @Step
    public void addFirstProductToCart() {
        productsPage.addFirstProductToCart();
        productsPage.clickContinueShopping();
    }

    @Step
    public void addSecondProductToCart() {
        productsPage.addSecondProductToCart();
        productsPage.clickContinueShopping();
    }

    @Step
    public void goToCart() {
        productsPage.clickViewCart();
    }

    @Step
    public void verifyCartPage() {
        boolean isCartVisible = cartPage.isCartPageVisible();
        Assert.assertTrue("Cart page should be visible", isCartVisible);
    }

    @Step
    public void verifyBothProductsInCart() {
        boolean bothProductsInCart = cartPage.areBothProductsInCart();
        Assert.assertTrue("Both products should be in cart", bothProductsInCart);

        // More specific verification
        cartPage.verifyCartHasItems(2);
    }

    @Step
    public void removeItemFromCart() {
        cartPage.removeItemFromCart();
    }

    @Step
    public void verifyCartIsEmpty() {
        waitFor(3).seconds();

        boolean isCartEmpty = cartPage.isCartEmpty();
        Assert.assertTrue("Cart should be empty", isCartEmpty);
    }
}