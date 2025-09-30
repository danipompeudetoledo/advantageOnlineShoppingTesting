package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;





public class Login {

    private WebDriver driver;

    @FindBy(css= "input[name='username']")
    private WebElement userNameInput;

    @FindBy(css="input[name='password']")
    private WebElement password;

    @FindBy(id="sign_in_btn")
    private WebElement signin;



    public Login(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void enterPassword(String pass){
        password.sendKeys(pass);

    }


    public void signIn (){
        signin.click();

    }












}
