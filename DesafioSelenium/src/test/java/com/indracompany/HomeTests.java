package com.indracompany;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

import com.indracompany.pages.BaseTest;
import com.indracompany.pages.HomePage;
import com.indracompany.pages.LoginPage;

public class HomeTests extends BaseTest {
    private HomePage homePage;
    private LoginPage loginPage;

    @Test
    public void VerificarLogout() throws InterruptedException {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        
        // Nos logueamos y clickamos en logout
        loginPage.realizarLogin("admin", "123456");
        Thread.sleep(2000);
        homePage.clickarBotonLogout();

        // Verificar que no está logueado
        Assert.assertFalse(driver.findElement(By.id("user-status")).getText().contains("Admin logado"));
    }
    
}
