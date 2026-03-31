package co.com.test.bonbonite.stepdefinitions;

import co.com.test.bonbonite.questions.ValidarEstadoRegistroIncompleto;
import co.com.test.bonbonite.questions.ValidarMensajeRegistro;
import co.com.test.bonbonite.questions.ValidarMensajeUsuarioRegistrado;
import co.com.test.bonbonite.task.LlenarFormularioRegistro;
import co.com.test.bonbonite.task.LlenarFormularioUsuarioExistente;
import co.com.test.bonbonite.task.RegistrarUsuario;
import co.com.test.bonbonite.utils.EnumCampoRegistro;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ValidarRegistroStepdefinitions {
    @Managed(driver = "chrome")
    WebDriver hisBrowser;
    private EnvironmentVariables environmentVariables;

    @Before
    public void setTheStage() {
        OnStage.setTheStage(Cast.ofStandardActors());
        theActorCalled("UsuarioFinal").can(BrowseTheWeb.with(hisBrowser));
    }

    @Dado("que el visitante ingresa al portal Bon-Bonite")
    public void queElVisitanteIngresaAlPortalBonBonite() {
        String baseUrl = environmentVariables.getProperty("webdriver.base.url");
        OnStage.theActorInTheSpotlight().attemptsTo(Open.url(baseUrl));
    }

    @Dado("que el cliente abre el formulario de registro")
    public void queElClienteAbreElFormularioDeRegistro() {
        theActorInTheSpotlight().attemptsTo(RegistrarUsuario.ir());
    }

    @Cuando("completa el registro con datos validos y confirma la creacion de cuenta")
    public void completaElRegistroConDatosValidosYConfirmaLaCreacionDeCuenta() {
        theActorInTheSpotlight().attemptsTo(LlenarFormularioRegistro.actualizar());
    }

    @Entonces("el sistema debe mostrar confirmacion de cuenta creada")
    public void elSistemaDebeMostrarConfirmacionDeCuentaCreada() {
        theActorInTheSpotlight().should(seeThat(ValidarMensajeRegistro.exitoso()));
    }

    @Cuando("intenta registrarse sin completar los campos obligatorios {string}")
    public void intentaRegistrarseSinCompletarLosCamposObligatorios(String campos) {
        List<EnumCampoRegistro> camposAOmitir = Arrays.stream(campos.split(","))
                .map(String::trim)
                .map(String::toUpperCase)
                .map(EnumCampoRegistro::valueOf)
                .collect(Collectors.toList());
        theActorInTheSpotlight().attemptsTo(LlenarFormularioRegistro.registrarseIncompleto(camposAOmitir));
    }

    @Entonces("el sistema no avanza en el registo")
    public void elSistemaNoAvanzaEnElRegisto() {
        theActorInTheSpotlight().should(seeThat(ValidarEstadoRegistroIncompleto.validacion()));
    }


    @Cuando("intenta registrarse con un correo ya existente")
    public void intentaRegistrarseConUnCorreoYaExistente() {
        theActorInTheSpotlight().attemptsTo(LlenarFormularioUsuarioExistente.llenarFormulario());
    }

    @Entonces("el sistema debe informar que el correo ya esta registrado")
    public void elSistemaDebeInformarQueElCorreoYaEstaRegistrado() {
        theActorInTheSpotlight().should(seeThat(ValidarMensajeUsuarioRegistrado.mensajeUsuarioRegistrado()));
    }
}
