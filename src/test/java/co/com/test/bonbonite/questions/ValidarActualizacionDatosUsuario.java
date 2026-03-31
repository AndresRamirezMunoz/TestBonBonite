package co.com.test.bonbonite.questions;

import net.serenitybdd.screenplay.Question;

import static co.com.test.bonbonite.userinterfaces.PaginaCuentaUsuario.*;

public class ValidarActualizacionDatosUsuario implements Question<Boolean> {
    @Override
    public Boolean answeredBy(net.serenitybdd.screenplay.Actor actor) {
        boolean isVisible = MENSAJE_ACTUALIZACION_DATOS_PERSONALES.resolveFor(actor).isVisible();
        String mensaje = MENSAJE_ACTUALIZACION_DATOS_PERSONALES.resolveFor(actor).getText();
        return isVisible && mensaje.equals(MENSAJE_ACTUALIZACION_EXITOSA);
    }

     public static ValidarActualizacionDatosUsuario validar() {
        return new ValidarActualizacionDatosUsuario();
    }
}
