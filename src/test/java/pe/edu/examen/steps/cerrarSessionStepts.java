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
import pe.edu.examen.pages.HomePage;
import pe.edu.examen.pages.PerfilesPages;
import pe.edu.examen.pages.loginPage;

public class cerrarSessionStepts {

    private AndroidDriver driver;
    private loginPage loginPage;
    private HomePage homePage;
    private PerfilesPages profilePage;
    @Before("@cerrarsession")
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new loginPage(driver);
        homePage = new HomePage(driver);
        profilePage = new PerfilesPages(driver);
    }

    @After("@cerrarsession")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario inicio sesion correctamente")
    public void logeo(){
        loginPage.login("admin@test.com","123456");

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: Login no exitoso"
        );
    }

    @When("hace clic en el menu de usuario")
    public void menu(){
        profilePage.openProfileMenu();

        Assertions.assertTrue(
                profilePage.isUserLoggedDisplayed(),
                "ERROR: No se visualiza información del usuario"
        );
    }

    @And("hace clic en cerrar sesion")
    public void sessioncerrada(){
        profilePage.logout();
        profilePage.confirmarCerrarSesion();
    }

    @Then("deberia regresar a la pantalla de login")
    public void irlogin(){
        Assertions.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "ERROR: No se regresó a la pantalla de login"
        );
    }

}
