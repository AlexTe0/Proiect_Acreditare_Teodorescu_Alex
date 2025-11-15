package proiect.acreditare.features.search;

import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;


@RunWith(SerenityRunner.class)
public class RegisterTest extends BaseTest {

    //Cont creat deja: Name: CiufleaSpataru, email: ciuflea.spataru@mail.com
    //Cont creat deja: Name: TronaldDump, email: tronald.dump@mail.com
    @Test
    public void registerNewUserTest() {
        registerSteps.goToRegistrationPage();
        registerSteps.enterName("JichaelMackson");
        registerSteps.enterEmail("jichael.mackson@mail.com");
        registerSteps.clickSignupButton();
        registerSteps.selectTitleMr();
        registerSteps.enterPassword("jillyBeanIsMyLover");
        registerSteps.enterFirstName("Jichael");
        registerSteps.enterLastName("Mackson");
        registerSteps.enterAddress("St. Heehee");
        registerSteps.selectCountry("India");
        registerSteps.enterState("Toningwash");
        registerSteps.enterCity("Toningwash");
        registerSteps.enterZipcode("30003");
        registerSteps.enterMobileNumber("555833833");
        registerSteps.createAccount();
        registerSteps.verifyAccountIsCreated();
        registerSteps.continueAfterRegistration();
        registerSteps.verifyLoggedInAs("TronaldDump");
    }

    @Test
    public void registerWithExistingEmailTest() {
        registerSteps.goToRegistrationPage();
        registerSteps.enterName("CiufleaSpataru");
        registerSteps.enterEmail("ciuflea.spataru@mail.com");
        registerSteps.clickSignupButton();
        registerSteps.verifyErrorMessageIsDisplayed();
    }
}