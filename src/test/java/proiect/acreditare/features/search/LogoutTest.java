package proiect.acreditare.features.search;

import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;
import proiect.acreditare.utils.Constants;


@RunWith(SerenityRunner.class)
public class LogoutTest extends BaseTest {

    @Test
    public void logoutUserTest() {
        //Repeta testul de login cu date valide
        logoutSteps.goToLoginPage();
        logoutSteps.enterLoginEmail(Constants.USER_EMAIL);
        logoutSteps.enterLoginPassword(Constants.USER_PASSWORD);
        logoutSteps.clickLoginButton();

        //Click pe butonul de logout
        logoutSteps.clickLogout();

        //Verificare daca a reusit logout - verifica daca s-a intors pe pagina de login
        logoutSteps.verifyOnLoginPage();
    }
}