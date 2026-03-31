package co.com.test.bonbonite.questions;

import co.com.test.bonbonite.utils.ManejoStrings;
import co.com.test.bonbonite.utils.EnumModulo;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import static co.com.test.bonbonite.userinterfaces.PaginaCarrito.CARRITO_VACIO;
import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.*;
import static co.com.test.bonbonite.userinterfaces.PaginaPricinpal.*;
import static co.com.test.bonbonite.userinterfaces.SubCategorias.*;
import static co.com.test.bonbonite.utils.EnumModulo.*;

public class ValidarProductosModulo implements Question<Boolean> {

    private final EnumModulo enumModulo;
   private final Set<EnumModulo> modulosSinSubcategoria = Set.of(CINTURONES, MI_CUENTA, CARRITO);

    public ValidarProductosModulo(String modulo) {
        this.enumModulo = EnumModulo.from(modulo.toLowerCase());
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String subCategorias = modulosSinSubcategoria.contains(enumModulo) ?
                "" : SUB_CATEGORIAS.resolveFor(actor).getText();
        List<WebElementFacade> productos = PRODUCTOS.resolveAllFor(actor);

        switch (enumModulo) {
            case ZAPATOS:
                for (String subCategoria : SUB_CATEGORIA_ZAPATOS) {
                    if (!subCategorias.contains(subCategoria)) {
                        return false;
                    }
                }
                List<String> tipoZato = ManejoStrings.singularizar(SUB_CATEGORIA_ZAPATOS);
                for (WebElementFacade producto : productos) {
                    String textoProducto = StringUtils.stripAccents(producto.getText());
                    boolean coincide = tipoZato.stream().anyMatch(textoProducto::contains);
                    if (coincide) {
                        return true;
                    }
                }
                return false;
            case BOLSOS:
                for (String subCategoria : SUB_CATEGORIA_BOLSOS) {
                    if (!subCategorias.contains(subCategoria)) {
                        return false;
                    }
                }
                List<String> tipoBolso = ManejoStrings.singularizar(SUB_CATEGORIA_BOLSOS);
                for (WebElementFacade producto : productos) {
                    String textoProducto = producto.getText();
                    boolean coincide = tipoBolso.stream().anyMatch(textoProducto::contains);
                    if (coincide) {
                        return true;
                    }
                }
                return false;
            case CINTURONES:
                for (WebElementFacade producto : productos) {
                    String textoProducto = StringUtils.stripAccents(producto.getText().toLowerCase());
                    String tipo = CINTURONES.toString().toLowerCase();
                    String tipoCinturon = ManejoStrings.singularizar(new String[]{tipo}).get(0).toLowerCase();
                    if (textoProducto.contains(tipoCinturon)) {
                        return true;
                    }
                }
                return false;
            case ACCESORIOS:
                for (String subCategoria : SUB_CATEGORIA_ACCESORIOS) {
                    if (!subCategorias.contains(subCategoria)) {
                        return false;
                    }
                }
                List<String> tipoAccesorio = ManejoStrings.singularizar(SUB_CATEGORIA_ACCESORIOS);
                for (WebElementFacade producto : productos) {
                    String textoProducto = producto.getText();
                    boolean coincide = tipoAccesorio.stream().anyMatch(textoProducto::contains);
                    if (coincide) {
                        return true;
                    }
                }
                return false;
            case OUTLET:
                for (String subCategoria : SUB_CATEGORIA_OUTLET) {
                    if (!subCategorias.contains(subCategoria)) {
                        return false;
                    }
                }
                List<String> tipoOutlet = ManejoStrings.singularizar(SUB_CATEGORIA_OUTLET);
                for (WebElementFacade producto : productos) {
                    String textoProducto = producto.getText();
                    boolean coincide = tipoOutlet.stream().anyMatch(textoProducto::contains);
                    if (coincide) {
                        return true;
                    }
                }
                return false;
            case MI_CUENTA:
                boolean cedula = CAMPO_USUARIO.resolveFor(actor).isVisible();
                boolean contrasena = CAMPO_CONTRASENA.resolveFor(actor).isVisible();
                boolean botonLogin = BOTON_LOGIN.resolveFor(actor).isVisible();
                return cedula & contrasena & botonLogin;
            case CARRITO:
                boolean carrito = CARRITO_VACIO.resolveFor(actor).isVisible();
                return carrito;
            default:
                throw new IllegalArgumentException("Módulo no reconocido: " + enumModulo);
        }
    }

    public static ValidarProductosModulo visualizarProductos(String modulo) {
        return new ValidarProductosModulo(modulo);
    }
}
