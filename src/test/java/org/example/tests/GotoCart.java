package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.ProductSearch;
import org.example.pages.ProductDetailPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GotoCart extends BaseTest {

    @Test
    void searchAndAddToCart() {
        ProductSearch searchPage = new ProductSearch(driver);
        ProductDetailPage detailPage = new ProductDetailPage(driver);

        searchPage.openSearch();
        searchPage.enterSearchText("Laptop");
        searchPage.clickSearchButton();

        searchPage.clickFirstResult();


        String productTitle = detailPage.getProductTitle();

        detailPage.clickAddToCart();
        detailPage.goToCart();

        assertTrue(driver.getPageSource().contains(productTitle),
                "The product should be in the cart but it was not found");
    }
}




