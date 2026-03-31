package co.com.test.bonbonite.task;

import co.com.test.bonbonite.interactions.DiligenciarFormularioRegistro;
import co.com.test.bonbonite.interactions.DiligenciarFormularioRegistroIncompleto;
import co.com.test.bonbonite.utils.EnumCampoRegistro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

import java.util.List;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class LlenarFormularioRegistro implements Task {

    private final List<EnumCampoRegistro> camposAOmitir;

    public LlenarFormularioRegistro(List<EnumCampoRegistro> camposAOmitir) {
        this.camposAOmitir = camposAOmitir;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if (!camposAOmitir.isEmpty()) {
            actor.attemptsTo(
                    DiligenciarFormularioRegistroIncompleto.omitiendo(camposAOmitir)
            );
        } else
            actor.attemptsTo(
                    DiligenciarFormularioRegistro.registrar()
            );
    }

    public static LlenarFormularioRegistro actualizar() {
        List<EnumCampoRegistro> camposAOmitir = List.of();
        return instrumented(LlenarFormularioRegistro.class, camposAOmitir);
    }

    public static Performable registrarseIncompleto(List<EnumCampoRegistro> camposAOmitir) {
        return instrumented(LlenarFormularioRegistro.class, camposAOmitir);
    }
}
