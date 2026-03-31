package co.com.test.bonbonite.interactions;

import co.com.test.bonbonite.models.UsuarioRegistro;
import co.com.test.bonbonite.utils.ManejoUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.*;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.*;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DiligenciarFormularioRegistro implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        UsuarioRegistro usuario = new UsuarioRegistro();
        actor.attemptsTo(
                Click.on(OPCION_REGISTRO),
                Enter.theValue(usuario.getCedula()).into(CAMPO_CEDULA),
                Enter.theValue(usuario.getNombre()).into(CAMPO_NOMBRE),
                Enter.theValue(usuario.getApellido()).into(CAMPO_APELLIDO),
                Enter.theValue(usuario.getCorreo()).into(CAMPO_CORREO),
                Enter.theValue(usuario.getContrasena()).into(CAMPO_CONTRASENA1),
                Enter.theValue(usuario.getContrasena()).into(CAMPO_CONTRASENA2),
                MoveMouse.to(OPCION_LOGIN),
                Click.on(CHECK_AUTORIZACION),
                Click.on(BOTON_REGISTRO)
        );
        ManejoUsuario.guardarUsuario(usuario);
    }

    public static DiligenciarFormularioRegistro registrar() {
        return instrumented(DiligenciarFormularioRegistro.class);
    }
}
