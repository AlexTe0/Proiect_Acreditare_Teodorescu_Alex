package proiect.acreditare.features.search;

import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;
import proiect.acreditare.utils.Constants;

@RunWith(SerenityRunner.class)
public class LoginTest extends BaseTest{

    @Test
    public void validLoginTest() {
        loginSteps.goToLoginPage();
        loginSteps.enterLoginEmail(Constants.USER_EMAIL);
        loginSteps.enterLoginPassword(Constants.USER_PASSWORD);
        loginSteps.clickLoginButton();
        loginSteps.verifyLoggedInSuccessfully();
    }

    @Test
    public void invalidLoginTest() {
        loginSteps.goToLoginPage();
        loginSteps.enterLoginEmail("ciufle@email.com");
        loginSteps.enterLoginPassword("Ciuflea1");
        loginSteps.clickLoginButton();
        loginSteps.verifyErrorMessage("Your email or password is incorrect!");
    }
}