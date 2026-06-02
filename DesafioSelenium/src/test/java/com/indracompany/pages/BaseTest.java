package com.indracompany.pages;

import java.net.URL;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
    // Nombre local del archivo .html
    // private final String urlBase = "file:///C:/Users/jfcasas/Documents/Local-QA/repos/DesafioSelenium/DesafioSelenium/src/test/resources/desafio_final_selenium_java.html";
    // Lo hacemos con path relativo
    private final URL urlBase = getClass().getClassLoader().getResource("desafio_final_selenium_java.html");
    protected WebDriver driver;


    @Before
    public final void iniciar() {
        driver = new ChromeDriver();
        // driver.get(urlBase);
        driver.get(urlBase.toString());
    }

    @After
    public void cerrar() throws InterruptedException{
        driver.quit();

    }

}
