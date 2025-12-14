package bookswagonTest;

import org.testng.annotations.Test;

import bookswagonBase.BooksWagonBase;


public class HomePageTest extends BooksWagonBase {

    @Test
    public void openFictionBestsellerCategory() {
        homePage.openFictionBestsellers();
    }
}
