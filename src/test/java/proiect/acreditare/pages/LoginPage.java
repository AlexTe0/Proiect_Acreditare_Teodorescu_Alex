package proiect.acreditare.pages;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {

    @FindBy(css = "input[data-qa='login-email']")
    private WebElementFacade loginEmailField;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElementFacade loginPasswordField;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElementFacade loginButton;

    @FindBy(css = "p[style='color: red;']")
    private WebElementFacade errorMessage;

    public void enterLoginEmail(String email) {
        typeInto(loginEmailField, email);
    }

    public void enterLoginPassword(String password) {
        typeInto(loginPasswordField, password);
    }

    public void clickLoginButton() {
        clickOn(loginButton);
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }

    public boolean isLoginButtonVisible() {
        return loginButton.isVisible();
    }
}
