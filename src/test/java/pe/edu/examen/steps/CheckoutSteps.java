package pe.edu.examen.steps;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pe.edu.examen.confi.AppiumConfig;
import pe.edu.examen.pages.*;

public class CheckoutSteps {
    private static AndroidDriver driver;
    private static loginPage loginPage;
    private static HomePage homePage;
    private static carritoPage cartPage;
    private static checkPagessss checkoutPage;

    @Before("@checkout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new loginPage(driver);
        homePage = new HomePage(driver);
        checkoutPage = new checkPagessss(driver);
        cartPage = new carritoPage(driver);
    }

    @After("@checkout")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario esta con credenciales validas")
    public void credencialesincorrectas() {
        loginPage.login("admin@test.com", "123456");
        Assertions.assertTrue(homePage.isHomePageDisplayed());
    }

    @Given("que el usuario tiene productos en el carrito")
    public void userconproductos() {
        homePage.addFirstProductToCart();
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed());
        Assertions.assertFalse(cartPage.isCartEmpty());
    }

    @When("procede al checkout")
    public void hacerchek() {
        cartPage.clickProceed();
        Assertions.assertTrue(checkoutPage.isInPage());
    }

    @And("ingresa los datos de envio")
    public void ingresardata() {
        checkoutPage.selectDefaultPayment();
    }

    @And("confirma la compra")
    public void confirmarcompra() {
        checkoutPage.confirmCheckout();
    }

    @Then("deberia ver el mensaje de compra existosa")
    public void vermensajedecompra() {
        Assertions.assertTrue(checkoutPage.isSuccessMessageDisplayed());
    }

    @Given("que el usuario tiene el carrito vacio")
    public void carritovacio() {
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed());
        Assertions.assertTrue(cartPage.isCartEmpty());
        cartPage.goBack();
    }

    @When("intenta proceder al checkout")
    public void intentocheck() {
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed());
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void vermensaje() {
        Assertions.assertTrue(cartPage.isCartEmpty());
    }

    @And("elimina la direccion de envio")
    public void dirdelete() {
        checkoutPage.cleanShippingAddress();
    }

    @Then("ver el mensaje de error")
    public void errormessage() {
        Assertions.assertTrue(checkoutPage.isErrorMessageDisplayed());
    }

}


