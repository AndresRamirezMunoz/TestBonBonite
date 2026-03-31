package co.com.test.bonbonite.stepdefinitions;

import co.com.test.bonbonite.questions.ValidarProductosModulo;
import co.com.test.bonbonite.task.IrAlModulo;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.model.util.EnvironmentVariables;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ValidarModulosStepdefinitions {
    private EnvironmentVariables environmentVariables;

    @Dado("que el cliente esta en la pagina principal")
    public void queElClienteEstaEnLaPaginaPrincipal() {
        String baseUrl = environmentVariables.getProperty("webdriver.base.url");
        theActorInTheSpotlight().attemptsTo(Open.url(baseUrl));
    }

    @Cuando("desde el menu principal navega al modulo {string}")
    public void desdeElMenuPrincipalNavegaAlModulo(String modulo) {
        theActorInTheSpotlight().attemptsTo(IrAlModulo.navegarAlModulo(modulo));
    }

    @Entonces("debe visualizar productos del modulo {string}")
    public void debeVisualizarElModulo(String modulo) {
        theActorInTheSpotlight().should(seeThat(ValidarProductosModulo.visualizarProductos(modulo)));
    }
}
