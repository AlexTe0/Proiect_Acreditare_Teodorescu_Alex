package proiect.acreditare.features.search;

import org.junit.Test;

public class SearchTest extends BaseTest{

    @Test
    public void searchForProductsTest() {
        searchSteps.goToProductsPage();
        searchSteps.verifyAllProductsPage();
        searchSteps.searchForProduct("Dress");
        searchSteps.verifySearchedProductsVisible();
        searchSteps.verifyProductsAreVisible();
    }
}
