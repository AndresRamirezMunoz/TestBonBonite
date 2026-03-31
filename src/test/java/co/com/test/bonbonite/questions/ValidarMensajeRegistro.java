package co.com.test.bonbonite.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.CAMPO_MENSAJE_REGISTRO;
import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.MESANJE_BIENVENIDA;

public class ValidarMensajeRegistro  implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        String mensajeRegistro = CAMPO_MENSAJE_REGISTRO.resolveFor(actor).getText();
        return  mensajeRegistro.contains(MESANJE_BIENVENIDA);
    }

    public static ValidarMensajeRegistro exitoso () {
        return new ValidarMensajeRegistro();
    }
}
