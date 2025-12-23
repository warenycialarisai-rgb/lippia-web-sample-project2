package lippia.web.steps;


import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.CartServices;
import lippia.web.services.InventoryServices;


public class InventorySteps extends PageSteps {

    @Then("verifico que el usuario es redirigido al home")
    public void Home() {
        InventoryServices.verificarHomePage();
    }

    @When("el usuario agrega {string} al carrito")
    public void Click(String productName) {
        InventoryServices.clickBotonAddToCart(productName);
    }

    @And("el usuario entra en su carrito")
    public void carrito() {
        InventoryServices.clickCarrito();
    }

}
