package co.com.test.bonbonite.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.targets.BaseTarget.the;

public class PaginaPricinpal {


    public static final Target BOTON_MI_CUENTA = the("Boton de Mi Cuenta")
            .locatedBy("//div[@id='toggle-account-menu']/a");
    public static final Target BOTON_CARRITO = the("Boton de Mi Cuenta")
            .locatedBy("(//a[@title='View your shopping cart'])[1]");
     public static final Target BOTON_CATEGORIA = the("Boton de categoria")
             .locatedBy("(//a[contains(@href, '{0}')])[1]");
    public static final Target SUB_CATEGORIAS = the("Componentes de subcategorias")
            .locatedBy("//div[contains(@class, 'product_cats')]/ul");
    public static final Target PRODUCTOS = the("Productos")
            .locatedBy("//div[@class=' group ']");




}
