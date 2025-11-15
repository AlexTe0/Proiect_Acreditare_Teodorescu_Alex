package proiect.acreditare.steps.serenity;

import net.thucydides.core.annotations.Step;
import org.junit.Assert;


public class RegisterSteps extends BaseSteps{

    @Step
    public void goToRegistrationPage() {
        homePage.clickSignupLogin();
    }

    @Step
    public void enterName(String name) {
        registerPage.enterName(name);
    }

    @Step
    public void enterEmail(String email) {
        registerPage.enterSignupEmail(email);
    }

    @Step
    public void clickSignupButton() {
        registerPage.clickSignup();
    }

    @Step
    public void selectTitleMr() {
        registerPage.selectTitleMr();
    }

    @Step
    public void enterPassword(String password) {
        registerPage.enterPassword(password);
    }

    @Step
    public void enterFirstName(String firstName) {
        registerPage.enterFirstName(firstName);
    }

    @Step
    public void enterLastName(String lastName) {
        registerPage.enterLastName(lastName);
    }

    @Step
    public void enterAddress(String address) {
        registerPage.enterAddress(address);
    }

    @Step
    public void selectCountry(String country) {
        registerPage.selectCountry(country);
    }

    @Step
    public void enterState(String state) {
        registerPage.enterState(state);
    }

    @Step
    public void enterCity(String city) {
        registerPage.enterCity(city);
    }

    @Step
    public void enterZipcode(String zipcode) {
        registerPage.enterZipcode(zipcode);
    }

    @Step
    public void enterMobileNumber(String mobileNumber) {
        registerPage.enterMobileNumber(mobileNumber);
    }

    @Step
    public void createAccount() {
        registerPage.clickCreateAccount();
    }

    @Step
    public void verifyAccountIsCreated() {
        String actualMessage = accountPage.getAccountCreatedMessage();
        Assert.assertEquals("ACCOUNT CREATED!", actualMessage);
    }

    @Step
    public void verifyLoggedInAs(String username) {
        String loggedInText = accountPage.getLoggedInUsername();
        Assert.assertTrue("Username should be displayed", loggedInText.contains(username));
    }

    @Step
    public void continueAfterRegistration() {
        accountPage.clickContinue();
    }

    @Step
    public void verifyErrorMessageIsDisplayed() {
        boolean isErrorVisible = accountPage.isErrorMessageVisible();
        Assert.assertTrue("Error message should be visible", isErrorVisible);
    }

    @Step
    public void verifyErrorMessage(String expectedMessage) {
        String actualMessage = accountPage.getErrorMessage();
        Assert.assertEquals("Error message should match", expectedMessage, actualMessage);
    }
}