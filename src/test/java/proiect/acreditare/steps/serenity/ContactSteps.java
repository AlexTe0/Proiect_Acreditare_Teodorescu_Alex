package proiect.acreditare.steps.serenity;

import net.thucydides.core.annotations.Step;
import org.junit.Assert;

public class ContactSteps extends BaseSteps {

    @Step
    public void goToContactPage() {
        contactPage.clickContactUs();
    }

    @Step
    public void fillContactForm(String name, String email, String subject, String message) {
        contactPage.enterName(name);
        contactPage.enterEmail(email);
        contactPage.enterSubject(subject);
        contactPage.enterMessage(message);
    }

    @Step
    public void submitContactForm() {
        contactPage.clickSubmit();

        //Click pe OK la mesajul de confirmare
        getDriver().switchTo().alert().accept();
    }

    @Step
    public void verifyHomeButtonVisible() {
        waitFor(3).seconds();

        boolean isHomeButtonVisible = contactPage.isHomeButtonVisible();
        Assert.assertTrue("Home button should be visible after successful form submission", isHomeButtonVisible);
    }
}