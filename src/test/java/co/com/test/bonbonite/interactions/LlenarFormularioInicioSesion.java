package co.com.test.bonbonite.interactions;

import co.com.test.bonbonite.models.UsuarioRegistro;
import co.com.test.bonbonite.utils.ManejoUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.*;
import static co.com.test.bonbonite.userinterfaces.PaginaPricinpal.BOTON_MI_CUENTA;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LlenarFormularioInicioSesion implements Interaction {
    @Override
    public <T extends Actor> void performAs(T actor) {
        UsuarioRegistro usuario = ManejoUsuario.cargarUsuario();
        assert usuario != null;
        actor.attemptsTo(
                WaitUntil.the(BOTON_MI_CUENTA, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BOTON_MI_CUENTA),
                Enter.theValue(usuario.getCedula()).into(CAMPO_USUARIO),
                Enter.theValue(usuario.getContrasena()).into(CAMPO_CONTRASENA),
                Click.on(BOTON_LOGIN)
        );
    }

    public static LlenarFormularioInicioSesion iniciarSesion() {
        return instrumented(LlenarFormularioInicioSesion.class);
    }
}
