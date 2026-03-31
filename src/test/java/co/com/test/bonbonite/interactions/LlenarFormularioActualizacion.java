package co.com.test.bonbonite.interactions;

import co.com.test.bonbonite.models.UsuarioRegistro;
import co.com.test.bonbonite.utils.EnumCampoActualizacion;
import co.com.test.bonbonite.utils.EnumPaginaCuentaUsuario;
import co.com.test.bonbonite.utils.ManejoUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;

import static co.com.test.bonbonite.userinterfaces.PaginaCuentaUsuario.*;
import static co.com.test.bonbonite.utils.EnumCampoActualizacion.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LlenarFormularioActualizacion implements Interaction {

    private final List<EnumCampoActualizacion> camposActualizar;

    public LlenarFormularioActualizacion(List<EnumCampoActualizacion> camposActualizar) {
        this.camposActualizar = camposActualizar;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        UsuarioRegistro usuario = ManejoUsuario.cargarUsuario();
        assert usuario != null;
        usuario.actualizarDatos(camposActualizar);
        actor.attemptsTo(
                WaitUntil.the(MENU_CUENTA.of(EnumPaginaCuentaUsuario.Datos.name()),
                        isVisible()).forNoMoreThan(10).seconds(),
                Click.on(MENU_CUENTA.of(EnumPaginaCuentaUsuario.Datos.name())),
                WaitUntil.the(BOTON_ACTUALIZAR_DATOS_PERSONALES,
                        isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BOTON_ACTUALIZAR_DATOS_PERSONALES)
        );
        if (camposActualizar.contains(NOMBRES)) {
            actor.attemptsTo(Enter.theValue(usuario.getNombre()).into(CAMPO_NOMBRES));
        }
        if (camposActualizar.contains(APELLIDOS)) {
            actor.attemptsTo(Enter.theValue(usuario.getApellido()).into(CAMPO_APELLIDOS));
        }
        if (camposActualizar.contains(FECHA_NACIMIENTO)) {
            actor.attemptsTo(Enter.theValue(usuario.getFechaNacimiento()).into(CAMPO_FECHA_NACIMIENTO));
        }
        if (camposActualizar.contains(CORREO)) {
            actor.attemptsTo(Enter.theValue(usuario.getCorreo()).into(CAMPO_CORREO));
        }
        if (camposActualizar.contains(GENERO)) {
            actor.attemptsTo(
                    Click.on(CAMPO_GENERO),
                    Click.on(OPCION_GENERO.of(usuario.getGenero()))
            );
        }
        if (camposActualizar.contains(TELEFONO)) {
            actor.attemptsTo(Enter.theValue(usuario.getTelefono()).into(CAMPO_TELEFONO));
        }

        actor.attemptsTo(Click.on(BOTON_GUARDAR_ACTUALIZACION));
        ManejoUsuario.guardarUsuario(usuario);
    }

    public static LlenarFormularioActualizacion llenarFormulario(List<EnumCampoActualizacion> camposActualizar) {
        return instrumented(LlenarFormularioActualizacion.class, camposActualizar);
    }
}
