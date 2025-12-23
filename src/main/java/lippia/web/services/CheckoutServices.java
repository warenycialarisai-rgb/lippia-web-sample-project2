package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.CartConstants;
import lippia.web.constants.CheckoutConstants;
import org.testng.Assert;


public class CheckoutServices extends ActionManager {

    public static void completarInputNombre(String nombre) {
        setInput(CheckoutConstants.INPUT_FIRSNAME_XPATH, nombre);
    }

    public static void completarInputApellido(String apellido) {
        setInput(CheckoutConstants.INPUT_lASTNAME_XPATH, apellido);
    }

    public static void completarInputCodigoPostal(String codigoPostal) {
        setInput(CheckoutConstants.INPUT_POSTALCODE_XPATH, codigoPostal);
    }

    public static void clickContinue() {
        click(CheckoutConstants.BUTTON_CONTINUE_XPATH);
    }

    public static void verificarProductosOverview(String producto1, String producto2) {
        waitVisibilities(CheckoutConstants.OVERVIEW_PRODUCT_NAME_XPATH, producto1);
        Assert.assertTrue(isPresent(CheckoutConstants.OVERVIEW_PRODUCT_NAME_XPATH, producto1));
        Assert.assertTrue(isPresent(CheckoutConstants.OVERVIEW_PRODUCT_NAME_XPATH, producto2));
    }

    public static void clickFinish() {
        click(CheckoutConstants.BUTTON_FINISH_XPATH);
    }

    public static void visualizarMensajeCompra(String mensaje) {
        String header = getText(CheckoutConstants.COMPLETE_HEADER_XPATH).trim();
        String text = getText(CheckoutConstants.COMPLETE_TEXT_XPATH).trim();
        Assert.assertTrue(
                mensaje.equals(header) || mensaje.equals(text)
        );
    }


}


