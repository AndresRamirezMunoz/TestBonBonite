package co.com.test.bonbonite.questions;

import co.com.test.bonbonite.models.UsuarioRegistro;
import co.com.test.bonbonite.utils.ManejoUsuario;
import net.serenitybdd.screenplay.Question;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.*;

public class ValidarInisionSesionExitoso implements Question<Boolean> {
    @Override
    public Boolean answeredBy(net.serenitybdd.screenplay.Actor actor) {
        UsuarioRegistro usuario = ManejoUsuario.cargarUsuario();
        assert usuario != null;
        String mensaje  = CAMPO_MENSAJE_BIENVENIDA_PERSONALIZADO.resolveFor(actor).getText();
        return  mensaje.contains(usuario.getNombre());
    }

    public static ValidarInisionSesionExitoso validar() {
        return new ValidarInisionSesionExitoso();
    }
}
