package co.com.test.bonbonite.interactions;

import co.com.test.bonbonite.models.UsuarioRegistro;
import co.com.test.bonbonite.utils.EnumCampoRegistro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.MoveMouse;

import java.util.List;

import static co.com.test.bonbonite.userinterfaces.PaginaMiCuenta.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DiligenciarFormularioRegistroIncompleto implements Interaction {

    private final List<EnumCampoRegistro> campoAOmitir;

    public DiligenciarFormularioRegistroIncompleto(List<EnumCampoRegistro> campoAOmitir) {
        this.campoAOmitir = campoAOmitir;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.remember("urlActual",  BrowseTheWeb.as(actor).getDriver().getCurrentUrl());
        UsuarioRegistro usuario = new UsuarioRegistro();
        actor.attemptsTo(
                Click.on(OPCION_REGISTRO)
        );
        if (campoAOmitir.contains(EnumCampoRegistro.CEDULA)) {
            actor.attemptsTo(Enter.theValue(usuario.getCedula()).into(CAMPO_CEDULA));
        }
        if (campoAOmitir.contains(EnumCampoRegistro.NOMBRE)) {
            actor.attemptsTo(Enter.theValue(usuario.getNombre()).into(CAMPO_NOMBRE));
        }
        if (campoAOmitir.contains(EnumCampoRegistro.APELLIDO)) {
            actor.attemptsTo(Enter.theValue(usuario.getApellido()).into(CAMPO_APELLIDO));
        }
        if (campoAOmitir.contains(EnumCampoRegistro.CORREO)) {
            actor.attemptsTo(Enter.theValue(usuario.getCorreo()).into(CAMPO_CORREO));
        }
        if (campoAOmitir.contains(EnumCampoRegistro.CONTRASENA)) {
            actor.attemptsTo(
                    Enter.theValue(usuario.getContrasena()).into(CAMPO_CONTRASENA1),
                    Enter.theValue(usuario.getContrasena()).into(CAMPO_CONTRASENA2)
            );
        }

        actor.attemptsTo(
                MoveMouse.to(OPCION_LOGIN),
                Click.on(CHECK_AUTORIZACION),
                Click.on(BOTON_REGISTRO)
        );
    }

    public static DiligenciarFormularioRegistroIncompleto omitiendo(List<EnumCampoRegistro> campos) {
        return instrumented(DiligenciarFormularioRegistroIncompleto.class, campos);
    }
}
