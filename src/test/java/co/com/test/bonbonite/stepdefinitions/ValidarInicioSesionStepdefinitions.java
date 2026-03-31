package co.com.test.bonbonite.stepdefinitions;

import co.com.test.bonbonite.questions.ValidarActualizacionDatosUsuario;
import co.com.test.bonbonite.questions.ValidarInisionSesionExitoso;
import co.com.test.bonbonite.task.ActualizarDatosUsuario;
import co.com.test.bonbonite.task.IniciarSesion;
import co.com.test.bonbonite.utils.EnumCampoActualizacion;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ValidarInicioSesionStepdefinitions {


    @Dado("que el cliente inicio sesion con una cuenta existente")
    public void queElClienteInicoSesionConUnaCuentaExistente() {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.iniciar()
        );
    }

    @Cuando("actualiza el campo {string} de contacto en Mi cuenta")
    public void actualizaSuNombreDeContactoEnMiCuenta(String campos) {
        List<EnumCampoActualizacion> camposActualizar = Arrays.stream(campos.split(","))
                .map(String::trim).map(String::toUpperCase).
                map(EnumCampoActualizacion::valueOf).collect(Collectors.toList());
        theActorInTheSpotlight().attemptsTo(ActualizarDatosUsuario.actualizar(camposActualizar));
    }

    @Entonces("el sistema debe confirmar que los datos fueron actualizados")
    public void elSistemaDebeConfirmarQueLosDatosFueronActualizados() {
        theActorInTheSpotlight().should(seeThat(ValidarActualizacionDatosUsuario.validar()));

    }

    @Entonces("el cliente debe visualizar su panel de cuenta")
    public void elClienteDebeVisualizarSuPanelDeCuenta() {
        theActorInTheSpotlight().should(seeThat(ValidarInisionSesionExitoso.validar()));
    }
}
