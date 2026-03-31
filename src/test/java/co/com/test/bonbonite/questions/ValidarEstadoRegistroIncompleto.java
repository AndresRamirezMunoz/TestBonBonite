package co.com.test.bonbonite.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.BOTON_REGISTRO;

public class ValidarEstadoRegistroIncompleto implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        String urlEsperada = actor.recall("urlActual").toString();
        String urlActual = BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
        boolean elementoVisible = BOTON_REGISTRO.resolveFor(actor).isVisible();
        return urlEsperada.equals(urlActual) & elementoVisible;
    }

    public static ValidarEstadoRegistroIncompleto validacion() {
        return new ValidarEstadoRegistroIncompleto();
    }
}
