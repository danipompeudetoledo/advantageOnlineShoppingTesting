package org.example.base;

import org.example.utilities.AdvDriver;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {

    protected  WebDriver driver;


    @BeforeAll

    void setUp(){
        driver = AdvDriver.getDriver();

        driver.get("https://www.advantageonlineshopping.com");
    }

    @AfterAll
    void tearDown(){
        AdvDriver.quitDriver();
    }
}
