package pe.edu.examen.steps;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pe.edu.examen.confi.AppiumConfig;
import pe.edu.examen.pages.HomePage;
import pe.edu.examen.pages.loginPage;
import io.cucumber.java.Before;
public class LoginSetps {

    private static AndroidDriver driver;
    private static loginPage loginPage;
    private static HomePage homePage;

    @Before
    public void setUp(){
        System.out.println("INICIANDO app");
        driver = AppiumConfig.getDriver();
        loginPage = new loginPage(driver);
        homePage = new HomePage(driver);
        System.out.println("app iniciada: " + (driver!=null));
        System.out.println("login fallido:" + (loginPage!=null));
    }

    @After
    public void tearDown(){
        System.out.println("CERRANDO app");
        AppiumConfig.quitDriver();
        driver = null;
        loginPage = null;
    }

    @Given("que este en login")
    public void estaenlogin(){
        Assertions.assertTrue(loginPage.isDisplayed());
    }

    @When("ingresa el email {string}")
    public void ingresemail(String email){
        loginPage.enterEmail(email);
    }

    @And("ingresa el password {string}")
    public void ingresecontra(String password){
        loginPage.enterPassword(password);
    }

    @And("hacer clic en el boton IniciarSession")
    public void clickIniciarsession(){
        loginPage.clickLoginButton();
    }

    @Then("debe estar en pantallaprincipal")
    public void pantallaprincipal(){
        Assertions.assertTrue(homePage.isHomePageDisplayed());
    }

    @Then("mensaje errror")
    public void mensajeerror(){
        Assertions.assertTrue(loginPage.ErrorMessageDisplayed());
    }
}
