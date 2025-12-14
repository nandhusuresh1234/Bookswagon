package bookswagonTest;

import org.testng.annotations.Test;

import bookswagonBase.BooksWagonBase;


public class CartTest extends BooksWagonBase {

    @Test
    public void goToCartAndBuyNow() {
        cartPage.openCart();
        cartPage.clickBuyNow();
    }
}
