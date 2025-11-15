package proiect.acreditare.pages;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends PageObject {

    // Signup form
    @FindBy(name = "name")
    private WebElementFacade nameField;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElementFacade signupEmailField;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElementFacade signupButton;

    // Account info
    @FindBy(id = "id_gender1")
    private WebElementFacade titleMrRadio;

    @FindBy(id = "password")
    private WebElementFacade passwordField;

    @FindBy(id = "first_name")
    private WebElementFacade firstNameField;

    @FindBy(id = "last_name")
    private WebElementFacade lastNameField;

    @FindBy(id = "address1")
    private WebElementFacade addressField;

    @FindBy(id = "country")
    private WebElementFacade countryDropdown;

    @FindBy(id = "state")
    private WebElementFacade stateField;

    @FindBy(id = "city")
    private WebElementFacade cityField;

    @FindBy(id = "zipcode")
    private WebElementFacade zipcodeField;

    @FindBy(id = "mobile_number")
    private WebElementFacade mobileNumberField;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElementFacade createAccountButton;

    public void enterName(String name) {
        typeInto(nameField, name);
    }

    public void enterSignupEmail(String email) {
        typeInto(signupEmailField, email);
    }

    public void clickSignup() {
        signupButton.click();
    }

    public void selectTitleMr() {
        clickOn(titleMrRadio);
    }

    public void enterPassword(String password) {
        typeInto(passwordField, password);
    }

    public void enterFirstName(String firstName) {
        typeInto(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        typeInto(lastNameField, lastName);
    }

    public void enterAddress(String address) {
        typeInto(addressField, address);
    }

    public void selectCountry(String country) {
        selectFromDropdown(countryDropdown, country);
    }

    public void enterState(String state) {
        typeInto(stateField, state);
    }

    public void enterCity(String city) {
        typeInto(cityField, city);
    }

    public void enterZipcode(String zipcode) {
        typeInto(zipcodeField, zipcode);
    }

    public void enterMobileNumber(String mobileNumber) {
        typeInto(mobileNumberField, mobileNumber);
    }

    public void clickCreateAccount() {
        createAccountButton.click();
    }

}