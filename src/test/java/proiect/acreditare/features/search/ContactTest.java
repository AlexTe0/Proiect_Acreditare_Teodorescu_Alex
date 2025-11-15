package proiect.acreditare.features.search;

import org.junit.Test;

public class ContactTest extends BaseTest {

    @Test
    public void contactUsFormTest() {
        //Click pe contact us
        contactSteps.goToContactPage();

        //Introduce numele, email, subiect si mesaj
        contactSteps.fillContactForm("Ciuflea Spataru", "ciuflea.spataru@mail.com", "Complaint", "I ordered woman clothing and I'm a man. I don't want another product, I just want to change the size. Thank you!");

        //Click pe submit apoi click pe OK la mesjaul de confirmare
        contactSteps.submitContactForm();

        //Verifica daca s-a reusit completarea - veririca daca este prezent butonul de return home)
        contactSteps.verifyHomeButtonVisible();
    }
}