package proiect.acreditare.steps.serenity;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.steps.ScenarioSteps;
import org.junit.Assert;
import proiect.acreditare.pages.HomePage;
import proiect.acreditare.pages.LoginPage;

public class LogoutSteps extends ScenarioSteps {

    private HomePage homePage;
    private LoginPage loginPage;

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
    public void clickLogout() {
        homePage.clickLogout();
    }

    @Step
    public void verifyOnLoginPage() {
        boolean isOnLoginPage = loginPage.isLoginButtonVisible();
        Assert.assertTrue("User should be on login page after logout", isOnLoginPage);
    }
}