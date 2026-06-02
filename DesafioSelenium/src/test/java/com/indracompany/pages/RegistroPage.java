package com.indracompany.pages;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import static org.junit.Assert.assertTrue;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistroPage {
    public WebDriver driver;

    @FindBy(id = "pet-name")
    public WebElement inputNombreMascota;

    @FindBy(id = "pet-owner")
    public WebElement inputNombreDueño;

    @FindBy(id = "pet-species")
    public WebElement listaEspecies;

    @FindBy(id = "pet-age")
    public WebElement textEdad;

    @FindBy(id = "pet-notes")
    public WebElement textObservaciones;

    @FindBy(id = "pet-vaccinated")
    public WebElement checkVacunado;

    @FindBy(id = "save-pet-button")
    public WebElement botonGuardar;

    @FindBy(id = "clear-form-button")
    public WebElement botonLimpiar;

    @FindBy(css = "#pets-table-body > tr")
    public List<WebElement> filasTablaRegistro;

    public RegistroPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickarBotonGuardar() {
        botonGuardar.click();
    }

    public void clickarBotonLimpiar() {
        botonLimpiar.click();
    }

    public void rellenarCamposRegistro(String nombreMascota, String nombreDueno, String especie, String edad,
            String observaciones, boolean vacunado) {
        inputNombreMascota.sendKeys(nombreMascota);
        inputNombreDueño.sendKeys(nombreDueno);
        Select opcionListaEspecies = new Select(listaEspecies);
        opcionListaEspecies.selectByValue(especie);
        textEdad.sendKeys(edad);
        textObservaciones.sendKeys(observaciones);
        checkVacunado.click();
    }

    public void verificarCamposVacios() {
        Assert.assertTrue((inputNombreMascota).getText().isEmpty());
        Assert.assertTrue((inputNombreDueño).getText().isEmpty());
        Select opcionListaEspecies = new Select(listaEspecies);
        Assert.assertTrue((opcionListaEspecies).getFirstSelectedOption().getText().contains("Selecione"));
        Assert.assertTrue((textEdad).getText().isEmpty());
        Assert.assertTrue((textObservaciones).getText().isEmpty());
        Assert.assertFalse(checkVacunado.isSelected());

    }

    public void verificarRegistro(String nombreMascota, String nombreDueno, String especie) {
        Assert.assertFalse(filasTablaRegistro.isEmpty());

        // Validar cantidad de filas en la tabla debe ser 4
        Assert.assertEquals(4, filasTablaRegistro.size());

        // Validar que la linea 3 contiene los datos del registro
        Assert.assertTrue(filasTablaRegistro.get(3).getText().contains(nombreMascota));
        Assert.assertTrue(filasTablaRegistro.get(3).getText().contains(nombreDueno));
        Assert.assertTrue(filasTablaRegistro.get(3).getText().contains(especie));

    }

    public void verificarMensajeAlerta() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Esperar a que aparezca el alert
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        // Validar el texto
        String mensaje = alert.getText();
        System.out.println(mensaje);

        assertTrue(mensaje.contains("Nome do Pet, Dono e Espécie"));

        // Aceptar el alert
        alert.accept();
    }

}
