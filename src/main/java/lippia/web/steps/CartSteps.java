package lippia.web.steps;

import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import lippia.web.services.CartServices;
import lippia.web.services.CheckoutServices;

public class CartSteps {

    @When("^hace click en Checkout$")
    public void clickCheckout() {
        CartServices.clickCheckout();
    }
}
