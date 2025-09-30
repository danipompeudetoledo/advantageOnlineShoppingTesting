package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductSearch {

    WebDriver driver;




    @FindBy(xpath = "//*[@id=\"searchform\"]/div/div/div[1]/input")
    private WebElement searchMenu;

    @FindBy(id = "autoComplete")
    private WebElement searchInput;

    @FindBy(xpath = "//button[@id='search']")
    private WebElement searchButton;

    @FindBy(css = ".autoCompleteCover .product img")
    private WebElement firstSearchResult;



    public ProductSearch(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    public void openSearch() {
        searchMenu.click();
    }

    public void enterSearchText(String product) {
        searchInput.sendKeys(product);
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public void clickFirstResult() {
        firstSearchResult.click();
    }
}






