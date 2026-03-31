package co.com.test.bonbonite.task;

import co.com.test.bonbonite.interactions.LlenarFormularioInicioSesion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IniciarSesion implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                LlenarFormularioInicioSesion.iniciarSesion()
        );
    }

    public static  IniciarSesion iniciar(){
        return instrumented(IniciarSesion.class);
    }
}
