package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.InventoryConstants;
import org.testng.Assert;

public class InventoryServices extends ActionManager {

    public static void verificarHomePage() {
        Assert.assertTrue(isPresent(InventoryConstants.TITULO_HOME_XPATH), "No se encuentra el elemento en la home page");
    }

    public static void clickBotonAddToCart(String productName){
        String normalizedName = productName.toLowerCase().replace(" ", "-");
        String finalXpath = String.format(InventoryConstants.BUTTON_ADDTOCART_XPATH, normalizedName);
        click(finalXpath);
    }

    public static void clickCarrito() {
        click(InventoryConstants.BUTTON_CART_XPATH);
    }

}