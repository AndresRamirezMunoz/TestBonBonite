package co.com.test.bonbonite.interactions;

import co.com.test.bonbonite.models.UsuarioRegistro;
import co.com.test.bonbonite.utils.ManejoUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.MoveMouse;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DiligenciarFormularioRegistroExistente implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        UsuarioRegistro usuario = ManejoUsuario.cargarUsuario();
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
    }

    public static DiligenciarFormularioRegistroExistente registrar() {
        return instrumented(DiligenciarFormularioRegistroExistente.class);
    }
}
