package org.example.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvDriver {
    private static WebDriver driver;

    public static WebDriver getDriver(){

        System.setProperty("webdriver.chrome.driver", "caminho/para/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        return driver;


    }


    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;

        }


    }
}


