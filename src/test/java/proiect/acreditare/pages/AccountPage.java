package proiect.acreditare.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

public class AccountPage extends PageObject {

    @FindBy(css = "li > a > b")
    private WebElementFacade loggedInUsername;

    //Mesaj de confirmare - cont creat cu success - Register
    @FindBy(css = "h2[data-qa='account-created']")
    private WebElementFacade accountCreatedMessage;

    //Mesaj de confirmare - cont deja existent/eroare - Register
    @FindBy(css = "p[style='color: red;']")
    private WebElementFacade errorMessage;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElementFacade continueButton;

    @FindBy(css = "ul.nav.navbar-nav li:nth-child(10) a")
    private WebElementFacade loggedInAsText;


    public String getLoggedInUsername() {
        return loggedInUsername.getText();
    }

    public String getAccountCreatedMessage() {
        return accountCreatedMessage.getText();
    }

    public void clickContinue() {
        continueButton.click();
    }

    public boolean isLoggedInAsDisplayed() {
        return loggedInAsText.isVisible();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }

    public boolean isErrorMessageVisible() {
        return errorMessage.isVisible();
    }

}