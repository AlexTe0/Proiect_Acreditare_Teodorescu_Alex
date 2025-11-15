package proiect.acreditare.pages;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

public class HomePage extends PageObject {

    @FindBy(css = "a[href='/login']")
    private WebElementFacade signupLoginLink;

    @FindBy(css = "a[href='/logout']")
    private WebElementFacade logoutLink;

    public void clickSignupLogin() {
        signupLoginLink.click();
    }

    public void clickLogout() {
        logoutLink.click();
    }
}