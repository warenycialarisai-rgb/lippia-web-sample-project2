package lippia.web.services;

import lippia.web.constants.CartConstants;


import static com.crowdar.core.actions.ActionManager.click;
import static com.crowdar.core.actions.ActionManager.waitPresence;

public class CartServices {


    public static void clickCheckout() {
        waitPresence(CartConstants.TITULO_CARRITO_XPATH);
        click(CartConstants.BUTTON_CHECKOUT_XPATH);
    }

}
