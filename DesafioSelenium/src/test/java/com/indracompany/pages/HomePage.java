package com.indracompany.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    public WebDriver driver;

    @FindBy (id = "logout-button")
    public WebElement botonLogout;

    @FindBy (id = "open-register-page")
    public WebElement botonRegistrar;


    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void clickarBotonLogout(){
        botonLogout.click();
    }

    public void clickarBotonRegistrar(){
        botonRegistrar.click();
    }
}
