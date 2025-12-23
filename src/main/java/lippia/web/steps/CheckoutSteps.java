package lippia.web.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lippia.web.services.CheckoutServices;

public class CheckoutSteps {


    @And("completa firstname con {string}")
    public void completarFirstname(String nombre) {
        CheckoutServices.completarInputNombre(nombre);
    }

    @And("completa lastname con {string}")
    public void completarLastname(String apellido) {
        CheckoutServices.completarInputApellido(apellido);
    }

    @And("completa codigo postal con {string}")
    public void completarCodigoPostal(String codigoPostal) {
        CheckoutServices.completarInputCodigoPostal(codigoPostal);
    }

    @And("^hace click en Continue$")
    public void clickContinue() {
        CheckoutServices.clickContinue();
    }

    @And("verifica que en Overview estan cargados los productos {string} y {string} agregados")
    public void verificaOverviewProductosAgregados(String opcion1, String opcion2) {
        CheckoutServices.verificarProductosOverview(opcion1, opcion2);
    }

    @And("^hace click en Finish$")
    public void clickFinish() {
        CheckoutServices.clickFinish();
    }

    @Then("verifico el mensaje de {string}")
    public void visualizaMensajeCompra(String mensaje) {
        CheckoutServices.visualizarMensajeCompra(mensaje);
    }




}
