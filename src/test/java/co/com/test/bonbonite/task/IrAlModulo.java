package co.com.test.bonbonite.task;

import co.com.test.bonbonite.utils.EnumModulo;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.test.bonbonite.userinterfaces.PaginaPricinpal.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class IrAlModulo implements Task {

    private final EnumModulo enumModulo;

    public IrAlModulo(String modulo) {
        this.enumModulo = EnumModulo.from(modulo.toLowerCase());
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        switch (enumModulo) {
            case MI_CUENTA:
                actor.attemptsTo(
                        WaitUntil.the(BOTON_MI_CUENTA, isClickable()).forNoMoreThan(10).seconds(),
                        Click.on(BOTON_MI_CUENTA)
                );
                break;

            case CARRITO:
                actor.attemptsTo(
                        WaitUntil.the(BOTON_CARRITO, isClickable()).forNoMoreThan(10).seconds(),
                        Click.on(BOTON_CARRITO)
                );
                break;

            default:
                actor.attemptsTo(
                        WaitUntil.the(BOTON_CATEGORIA.of(enumModulo.name().toLowerCase()), isClickable()).forNoMoreThan(10).seconds(),
                        Click.on(BOTON_CATEGORIA.of(enumModulo.name().toLowerCase()))
                );
                break;
        }
    }

    public static IrAlModulo navegarAlModulo(String modulo) {
        return instrumented(IrAlModulo.class, modulo);
    }
}
