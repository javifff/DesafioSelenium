package com.indracompany;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

import com.indracompany.pages.BaseTest;
import com.indracompany.pages.LoginPage;


public class LoginTests extends BaseTest {
    private LoginPage loginPage;

    @Test
    public void VerificarAccesoSinIniciarSesion() {
        loginPage = new LoginPage(driver);
        loginPage.clicarkHome();
    
        // Verificar el mensaje de error al acceder a Home sin iniciar sesion
        Assert.assertTrue(driver.findElement(By.id("login-global-error")).isDisplayed());
        // Verificar que no está logueado
        Assert.assertFalse(driver.findElement(By.id("user-status")).getText().contains("Admin logado"));

    }

    @Test
    public void VerificarLoginCredencialesIncorrectas() throws InterruptedException{
        loginPage = new LoginPage(driver);
        loginPage.realizarLogin("admin", "incorrecta");

        // Verificar login incorrecto
        Assert.assertTrue(driver.findElement(By.id("login-error")).isDisplayed());
        // Verificar que no está logueado
        Assert.assertFalse(driver.findElement(By.id("user-status")).getText().contains("Admin logado"));
    }

    @Test
    public void VerificarLoginCredencialesCorrectas() {
        loginPage = new LoginPage(driver);
        loginPage.realizarLogin("admin", "123456");

        // Verificar login correcto
        Assert.assertTrue(driver.findElement(By.id("login-success")).isDisplayed());
        // Verificar que si está logueado
        Assert.assertTrue(driver.findElement(By.id("user-status")).getText().contains("Admin logado"));
    }
}
