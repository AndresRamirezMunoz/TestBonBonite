package co.com.test.bonbonite.task;

import co.com.test.bonbonite.interactions.LlenarFormularioActualizacion;
import co.com.test.bonbonite.utils.EnumCampoActualizacion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.util.List;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ActualizarDatosUsuario implements Task {

    private final List<EnumCampoActualizacion> camposActualizar;

    public ActualizarDatosUsuario(List<EnumCampoActualizacion> camposActualizar) {
        this.camposActualizar = camposActualizar;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(LlenarFormularioActualizacion.llenarFormulario(camposActualizar));
    }

    public static ActualizarDatosUsuario actualizar(List<EnumCampoActualizacion> camposActualizar) {
        return instrumented(ActualizarDatosUsuario.class, camposActualizar);
    }
}
