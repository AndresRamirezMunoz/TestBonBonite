package co.com.test.bonbonite.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/inicioSesion/validar_inicio_sesion.feature")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "co.com.test.bonbonite.stepdefinitions")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, io.cucumber.core.plugin.SerenityReporterParallel, html:target/site/serenity/index.html, json:target/site/serenity/cucumber.json")
public class ValidarInicioSesionRunner {
}
