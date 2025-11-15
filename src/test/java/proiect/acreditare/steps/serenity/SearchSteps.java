package proiect.acreditare.steps.serenity;

import net.thucydides.core.annotations.Step;
import org.junit.Assert;

public class SearchSteps extends BaseSteps{
    @Step
    public void goToProductsPage() {
        productsPage.clickProductsButton();
    }

    @Step
    public void verifyAllProductsPage() {
        boolean isOnProductsPage = productsPage.isAllProductsPageVisible();
        Assert.assertTrue("ALL PRODUCTS page should be visible", isOnProductsPage);

        String titleText = productsPage.getAllProductsTitleText();
        Assert.assertTrue("Title should contain ALL PRODUCTS", titleText.contains("ALL PRODUCTS"));
    }

    @Step
    public void searchForProduct(String productName) {
        productsPage.enterSearchTerm(productName);
        productsPage.clickSearchButton();
    }

    @Step
    public void verifySearchedProductsVisible() {
        boolean isSearchedProductsVisible = productsPage.isSearchedProductsVisible();
        Assert.assertTrue("SEARCHED PRODUCTS title should be visible", isSearchedProductsVisible);

        String searchedTitleText = productsPage.getSearchedProductsTitleText();
        Assert.assertTrue("Title should contain SEARCHED PRODUCTS", searchedTitleText.contains("SEARCHED PRODUCTS"));
    }

    @Step
    public void verifyProductsAreVisible() {
        boolean areProductsVisible = productsPage.areProductsVisible();
        Assert.assertTrue("Products should be visible", areProductsVisible);
    }

}
