package co.com.test.bonbonite.questions;

import co.com.test.bonbonite.models.UsuarioRegistro;
import co.com.test.bonbonite.utils.ManejoUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.CAMPO_CUENTA_REGISTRADA;

public class ValidarMensajeUsuarioRegistrado implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {
        UsuarioRegistro usuario = ManejoUsuario.cargarUsuario();
        String mensaje = CAMPO_CUENTA_REGISTRADA.resolveFor(actor).getText();
        return CAMPO_CUENTA_REGISTRADA.resolveFor(actor).isVisible() &&
                mensaje.contains(usuario.getCorreo());
    }

    public static ValidarMensajeUsuarioRegistrado mensajeUsuarioRegistrado() {
        return new ValidarMensajeUsuarioRegistrado();
    }
}
