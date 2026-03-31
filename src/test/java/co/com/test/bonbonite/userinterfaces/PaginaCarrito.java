package co.com.test.bonbonite.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.targets.BaseTarget.the;

public class PaginaCarrito {

    public static final Target CARRITO_VACIO = the("Carrito vacio")
            .locatedBy("(//div[contains(@class, 'woocommerce')]/div)[3]");
}
