package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAccount {

    private WebDriver driver;

    @FindBy(css= "input[name='emailRegisterPage']")
    private WebElement emailInput;

    @FindBy(css="input[name='usernameRegisterPage']")
    private WebElement userNameInput;

    @FindBy(css="input[name='passwordRegisterPage']")
    private WebElement passwordInput;


    @FindBy(css="input[name='confirm_passwordRegisterPage']")
    private WebElement passwordAgain;

    @FindBy(css="input[name='first_nameRegisterPage']")
    private WebElement inputFirstName;


    @FindBy(css="input[name='last_nameRegisterPage']")
    private WebElement inputLastName;

    @FindBy(css="input[name='phone_numberRegisterPage']")
    private  WebElement inputphone;

    //country


    @FindBy(css = "input[name='cityRegisterPage']")
    private WebElement inputCity;

    @FindBy(css="input[name='addressRegisterPage']")
    private  WebElement inputAdress;

    @FindBy(css = "input[name='state_/_province_/_regionRegisterPage']")
    private WebElement inputStateProvince;


    @FindBy(css = "input[name='postal_codeRegisterPage']")
    private WebElement inputPostalCode;

    @FindBy(css = "input[name='allowOffersPromotion']")
    private WebElement checkBoxOne;

    @FindBy(css = "input[name='i_agree']")
    private WebElement checkBoxtwo;

    @FindBy(id = "register_btn")
    private WebElement register;











    public CreateAccount(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void enterUserName(String userName){
        userNameInput.sendKeys(userName);

    }


    public void enterEmail(String email){
        emailInput.sendKeys(email);

    }



    public void password(String password){
        passwordInput.sendKeys(password);

    }

    public void confirmPassword(String confirmPassword){
        passwordAgain.sendKeys(confirmPassword);

    }

    public void firstName(String firstName){
        inputFirstName.sendKeys(firstName);

    }

    public void lastName(String lastName ){
        inputLastName.sendKeys(lastName);

    }

    public void phoneNumber(String phoneNumber){
        inputphone.sendKeys(phoneNumber);
    }
    public void country(String country){

    }
    public void city(String city){
        inputCity.sendKeys(city);

    }
    public void adress (String adress){
        inputAdress.sendKeys(adress);


    }

    public void state ( String state){
        inputStateProvince.sendKeys(state);

    }

    public void postalCode(String pCode){
        inputPostalCode.sendKeys(pCode);

    }

    public void firsCheckBox(String firstBox){
        checkBoxOne.click();


    }
    public void sndCheckBox(String ndBox){
        checkBoxtwo.click();

    }

    public void register(){
        register.click();

    }








}
