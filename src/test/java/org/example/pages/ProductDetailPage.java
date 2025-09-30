package org.example.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage {
    WebDriver driver;

    public ProductDetailPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath = "//button[contains(@name, 'save_to_cart')]")
    private WebElement addToCartButton;

    @FindBy(xpath = "//h1[@class='roboto-regular screen768 ng-binding']")
    private WebElement productTitle;

    @FindBy(id = "shoppingCartLink")
    private WebElement cartButton;


    public String getProductTitle() {
        return productTitle.getText();
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public void goToCart() {
        cartButton.click();
    }
}
