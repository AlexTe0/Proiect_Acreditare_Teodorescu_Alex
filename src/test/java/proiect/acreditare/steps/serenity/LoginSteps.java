package proiect.acreditare.steps.serenity;

import net.thucydides.core.annotations.Step;
import org.junit.Assert;

public class LoginSteps extends BaseSteps {

    @Step
    public void goToLoginPage() {
        homePage.clickSignupLogin();
    }

    @Step
    public void enterLoginEmail(String email) {
        loginPage.enterLoginEmail(email);
    }

    @Step
    public void enterLoginPassword(String password) {
        loginPage.enterLoginPassword(password);
    }

    @Step
    public void clickLoginButton() {
        loginPage.clickLoginButton();
    }

    @Step
    public void verifyLoggedInSuccessfully() {
        //Verifica daca textul "Logged in as" este vizibil pe pagina
        boolean isLoggedIn = accountPage.isLoggedInAsDisplayed();
        Assert.assertTrue("User should be logged in and see 'Logged in as' text", isLoggedIn);
    }

    @Step
    public void verifyErrorMessage(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals("Error message should match", expectedMessage, actualMessage);
    }
}