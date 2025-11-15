package proiect.acreditare.features.search;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import proiect.acreditare.steps.serenity.*;
import proiect.acreditare.utils.Constants;
import org.openqa.selenium.By;

@RunWith(SerenityRunner.class)
public class BaseTest {

    //protected - face sa fie vizibil doar in pachetul features
    @Managed(uniqueSession = true)
    protected WebDriver driver;

    @Steps
    protected RegisterSteps registerSteps;

    @Steps
    protected LoginSteps loginSteps;

    @Steps
    protected LogoutSteps logoutSteps;

    @Steps
    protected SearchSteps searchSteps;

    @Steps
    protected CartSteps cartSteps;

    @Steps
    protected ContactSteps contactSteps;

    @Steps
    protected CheckoutSteps checkoutSteps;

    @Before
    public void initTests(){
        driver.manage().window().maximize();
        driver.get(Constants.BASE_URL);
        driver.findElement(By.cssSelector("button.fc-cta-consent")).click();
    }


}
