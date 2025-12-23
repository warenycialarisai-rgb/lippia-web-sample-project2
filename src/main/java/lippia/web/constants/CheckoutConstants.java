package lippia.web.constants;

public class CheckoutConstants {


    public static final String INPUT_FIRSNAME_XPATH = "xpath://input[@id='first-name']";

    public static final String INPUT_lASTNAME_XPATH = "xpath://input[@id='last-name']";

    public static final String INPUT_POSTALCODE_XPATH = "xpath://input[@id='postal-code']";

    public static final String BUTTON_CONTINUE_XPATH = "xpath://input[@id='continue']";

    public static final String BUTTON_FINISH_XPATH = "xpath://button[@id='finish']";

    public static final String OVERVIEW_PRODUCT_NAME_XPATH = "xpath://div[@class='cart_item']//div[@class='inventory_item_name' and normalize-space(text())='%s']";

    public static final String COMPLETE_HEADER_XPATH = "xpath://h2[@data-test='complete-header']";
    public static final String COMPLETE_TEXT_XPATH   = "xpath://div[@data-test='complete-text']";
}
