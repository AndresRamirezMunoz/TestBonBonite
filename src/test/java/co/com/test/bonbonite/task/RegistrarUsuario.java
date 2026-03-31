package co.com.test.bonbonite.task;

import co.com.test.bonbonite.interactions.DiligenciarFormularioRegistro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static co.com.test.bonbonite.userinterfaces.PaginaPricinpal.BOTON_MI_CUENTA;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarUsuario implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BOTON_MI_CUENTA)
        );
    }

    public static RegistrarUsuario ir() {
        return instrumented(RegistrarUsuario.class);
    }
}
