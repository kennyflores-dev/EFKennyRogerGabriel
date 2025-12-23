package pe.edu.examen.steps;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pe.edu.examen.confi.AppiumConfig;
import pe.edu.examen.pages.HomePage;
import pe.edu.examen.pages.catalogoPage;
import pe.edu.examen.pages.loginPage;

public class CatalogosSteps {
    private AndroidDriver driver;
    private loginPage loginPage;
    private HomePage homePage;
    private catalogoPage catalogPage;

    @Before
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new loginPage(driver);
        homePage = new HomePage(driver);
        catalogPage = new catalogoPage(driver);
    }

    @After("@catal")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void usuariologueado(){
        loginPage.login("admin@test.com","123456");
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se pudo iniciar sesión"
        );
    }

    @When("navega al catalogo de productos")
    public void nevega(){
        Assertions.assertTrue(
                catalogPage.isCatalogDisplayed(),
                "ERROR: No se visualiza el catálogo"
        );
    }

    @Then("deberia ver la lista de productos disponibles")
    public void listaproductos(){
        Assertions.assertTrue(
                catalogPage.areProductsDisplayed(),
                "ERROR: No hay productos visibles"
        );
    }

    @Given("que el usuario esta en el catalogo")
    public void catalogo(){
        Assertions.assertTrue(
                catalogPage.isCatalogDisplayed(),
                "ERROR: Usuario no está en el catálogo"
        );
    }

    @When("busca el producto {string}")
    public void buscarprod(String product){
        catalogPage.searchProduct(product);
    }

    @Then("deberia ver productos que contengan {string}")
    public void verproductbuscados(String product){
        Assertions.assertTrue(
                catalogPage.isProductContainingText(product),
                "ERROR: El producto buscado no aparece"
        );
    }

    @When("filtra productos por la categoria {string}")
    public void buscarcat(String category){
        catalogPage.filterByCategory(category);
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void productocat(String category){
        Assertions.assertTrue(
                catalogPage.areProductsDisplayed(),
                "ERROR: No se muestran productos de la categoría " + category
        );
    }
}