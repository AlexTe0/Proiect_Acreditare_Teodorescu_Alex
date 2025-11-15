package proiect.acreditare.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends PageObject {

    @FindBy(css = "a.btn.btn-default.check_out")
    private WebElementFacade proceedToCheckoutButton;

    @FindBy(name = "message")
    private WebElementFacade commentField;

    @FindBy(css = "a[href*='/payment']")
    private WebElementFacade placeOrderButton;

    @FindBy(name = "name_on_card")
    private WebElementFacade nameOnCardField;

    @FindBy(name = "card_number")
    private WebElementFacade cardNumberField;

    @FindBy(name = "cvc")
    private WebElementFacade cvcField;

    @FindBy(name = "expiry_month")
    private WebElementFacade expiryMonthField;

    @FindBy(name = "expiry_year")
    private WebElementFacade expiryYearField;

    @FindBy(id = "submit")
    private WebElementFacade payButton;

    @FindBy(css = "a[href*='/download_invoice']")
    private WebElementFacade downloadInvoiceButton;

    public void clickProceedToCheckout() {
        proceedToCheckoutButton.click();
    }

    public void enterComment(String comment) {
        typeInto(commentField, comment);
    }

    public void clickPlaceOrder() {
        placeOrderButton.click();
    }

    public void fillPaymentDetails(String name, String cardNumber, String cvc, String month, String year) {
        typeInto(nameOnCardField, name);
        typeInto(cardNumberField, cardNumber);
        typeInto(cvcField, cvc);
        typeInto(expiryMonthField, month);
        typeInto(expiryYearField, year);
    }

    public void clickPayButton() {
        withAction().sendKeys(org.openqa.selenium.Keys.PAGE_DOWN).perform();
        waitFor(2).seconds();
        payButton.click();
    }

    public boolean isDownloadInvoiceVisible() {
        return downloadInvoiceButton.isVisible();
    }
}