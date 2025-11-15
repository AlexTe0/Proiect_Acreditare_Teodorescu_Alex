package proiect.acreditare.features.search;

import org.junit.Test;
import proiect.acreditare.utils.Constants;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() {
        //Incepe cu testul de login cu date valide
        loginSteps.goToLoginPage();
        loginSteps.enterLoginEmail(Constants.USER_EMAIL);
        loginSteps.enterLoginPassword(Constants.USER_PASSWORD);
        loginSteps.clickLoginButton();
        loginSteps.verifyLoggedInSuccessfully();

        //Adauga primul produs in cos apoi merge in cos
        cartSteps.goToProductsPage();
        cartSteps.addFirstProductToCart();
        cartSteps.goToCart();

        //Realizeaza procesul de introducerea datelor si plata
        checkoutSteps.proceedToCheckout();
        checkoutSteps.enterComment("Comanda");
        checkoutSteps.placeOrder();
        checkoutSteps.fillPaymentDetails();
        checkoutSteps.confirmPayment();
        checkoutSteps.verifyOrderSuccess();
    }
}