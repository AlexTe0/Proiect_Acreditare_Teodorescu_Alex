package proiect.acreditare.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends PageObject {

    @FindBy(css = "a[href='/products']")
    private WebElementFacade productsButton;

    @FindBy(css = "h2.title.text-center")
    private WebElementFacade allProductsTitle;

    @FindBy(id = "search_product")
    private WebElementFacade searchInput;

    @FindBy(id = "submit_search")
    private WebElementFacade searchButton;

    @FindBy(css = "h2.title.text-center")
    private WebElementFacade searchedProductsTitle;

    @FindBy(css = "div.productinfo")
    private WebElementFacade productResults;

    @FindBy(css = "a[data-product-id='1']")
    private WebElementFacade firstProductAddToCart;

    @FindBy(css = "a[data-product-id='2']")
    private WebElementFacade secondProductAddToCart;

    @FindBy(css = "button.btn-success")
    private WebElementFacade continueShoppingButton;

    @FindBy(css = "a[href='/view_cart']")
    private WebElementFacade viewCartButton;

    public void clickProductsButton() {
        productsButton.click();
    }

    public boolean isAllProductsPageVisible() {
        return allProductsTitle.isVisible();
    }

    public String getAllProductsTitleText() {
        return allProductsTitle.getText();
    }

    public void enterSearchTerm(String productName) {
        typeInto(searchInput, productName);
    }

    public void clickSearchButton() {
        clickOn(searchButton);
    }

    public boolean isSearchedProductsVisible() {
        return searchedProductsTitle.isVisible();
    }

    public String getSearchedProductsTitleText() {
        return searchedProductsTitle.getText();
    }

    public boolean areProductsVisible() {
        return productResults.isVisible();
    }

    public void addFirstProductToCart() {
        // Scroll down in josul paginii astfel incat sa fie vizibil butonul de add to cart
        // Butonul nu este vizibil din cauza unei reclame
        withAction().sendKeys(org.openqa.selenium.Keys.PAGE_DOWN).perform();
        waitFor(2).seconds();
        firstProductAddToCart.click();
    }

    public void addSecondProductToCart() {
        waitFor(2).seconds();
        secondProductAddToCart.click();
    }

    public void clickContinueShopping() {
        continueShoppingButton.click();
    }

    public void clickViewCart() {
        viewCartButton.click();
    }
}
