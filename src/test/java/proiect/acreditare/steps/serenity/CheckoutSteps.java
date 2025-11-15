package proiect.acreditare.steps.serenity;

import net.thucydides.core.annotations.Step;
import org.junit.Assert;

public class CheckoutSteps extends BaseSteps {

    @Step
    public void proceedToCheckout() {
        checkoutPage.clickProceedToCheckout();
    }

    @Step
    public void enterComment(String comment) {
        checkoutPage.enterComment(comment);
    }

    @Step
    public void placeOrder() {
        checkoutPage.clickPlaceOrder();
    }

    @Step
    public void fillPaymentDetails() {
        //Introduce datele: numele si datele cardului: numar, cod securitate spate, luna/anul expirarii
        checkoutPage.fillPaymentDetails("Ciuflea Spataru", "1234567890", "101", "01", "2030");
    }

    @Step
    public void confirmPayment() {
        checkoutPage.clickPayButton();
    }

    @Step
    public void verifyOrderSuccess() {
        waitFor(2).seconds();
        boolean isInvoiceVisible = checkoutPage.isDownloadInvoiceVisible();
        Assert.assertTrue("Download Invoice button should be visible after successful order", isInvoiceVisible);
    }
}