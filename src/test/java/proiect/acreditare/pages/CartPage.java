package proiect.acreditare.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class CartPage extends PageObject {

    @FindBy(css = "tr[id^='product']")
    private List<WebElementFacade> cartItems;

    @FindBy(css = "#cart_info_table")
    private WebElementFacade cartTable;

    @FindBy(css = "a.cart_quantity_delete")
    private WebElementFacade deleteItemButton;

    @FindBy(css = "b")
    private WebElementFacade cartEmptyText;

    public boolean isCartPageVisible() {
        return cartTable.isVisible();
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean areBothProductsInCart() {
        return getCartItemCount() >= 2;
    }

    public void verifyCartHasItems(int expectedCount) {
        int actualCount = getCartItemCount();
        if (actualCount != expectedCount) {
            throw new AssertionError("Expected " + expectedCount + " items in cart, but found " + actualCount);
        }
    }

    public void removeItemFromCart() {
        deleteItemButton.click();
    }

    public boolean isCartEmpty() {
        return cartEmptyText.getText().contains("Cart is empty");
    }
}