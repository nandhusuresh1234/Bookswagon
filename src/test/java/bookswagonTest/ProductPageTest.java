package bookswagonTest;

import org.testng.annotations.Test;

import bookswagonBase.BooksWagonBase;


public class ProductPageTest extends BooksWagonBase {

    @Test
    public void selectBookAndAddToCart() {
    	
    	
        productPage.sortByPriceLowToHigh();
        productPage.selectAkbarBirbalBook();
        productPage.addToCart();
        }
    }

