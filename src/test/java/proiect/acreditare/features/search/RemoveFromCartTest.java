package proiect.acreditare.features.search;

import org.junit.Test;

public class RemoveFromCartTest extends BaseTest {

    @Test
    public void removeProductFromCartTest() {
        cartSteps.goToProductsPage();
        cartSteps.addFirstProductToCart();
        cartSteps.goToCart();
        cartSteps.removeItemFromCart();
        cartSteps.verifyCartIsEmpty();
    }
}