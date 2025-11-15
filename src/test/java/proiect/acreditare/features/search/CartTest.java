package proiect.acreditare.features.search;

import org.junit.Test;

public class CartTest extends BaseTest {

    @Test
    public void addProductsToCartTest() {

        cartSteps.goToProductsPage();
        // Adauga primul produs in cos (grupat - adauga primul produs apoi click pe continua cumparaturile)
        cartSteps.addFirstProductToCart();

        // Adauga al doilea produs in cos (grupat - adauga al doilea produs apoi click pe continua cumparaturile)
        cartSteps.addSecondProductToCart();

        //Vizualizam cosul
        cartSteps.goToCart();

        //Verificam daca ambele produse au fost adaugate in cos
        cartSteps.verifyCartPage();
        cartSteps.verifyBothProductsInCart();
    }
}