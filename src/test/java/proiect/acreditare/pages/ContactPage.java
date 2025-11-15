package proiect.acreditare.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class ContactPage extends PageObject {

    @FindBy(css = "a[href='/contact_us']")
    private WebElementFacade contactUsButton;

    @FindBy(name = "name")
    private WebElementFacade nameField;

    @FindBy(name = "email")
    private WebElementFacade emailField;

    @FindBy(name = "subject")
    private WebElementFacade subjectField;

    @FindBy(name = "message")
    private WebElementFacade messageField;

    @FindBy(name = "submit")
    private WebElementFacade submitButton;

    @FindBy(linkText = "Home")
    private WebElementFacade homeButton;

    public void clickContactUs() {
        contactUsButton.click();
    }

    public void enterName(String name) {
        typeInto(nameField, name);
    }

    public void enterEmail(String email) {
        typeInto(emailField, email);
    }

    public void enterSubject(String subject) {
        typeInto(subjectField, subject);
    }

    public void enterMessage(String message) {
        typeInto(messageField, message);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public boolean isHomeButtonVisible() {
        return homeButton.isVisible();
    }

    public void clickHomeButton() {
        homeButton.click();
    }
}