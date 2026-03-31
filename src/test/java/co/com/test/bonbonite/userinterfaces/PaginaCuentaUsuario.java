package co.com.test.bonbonite.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.targets.BaseTarget.the;

public class PaginaCuentaUsuario {


public static final String MENSAJE_ACTUALIZACION_EXITOSA = "Datos personales actualizados correctamente";

    public static final Target MENU_CUENTA = the("Menú de cuenta {0}").
            locatedBy("(//a[contains(text(), '{0}')])[3]");
    public static final Target MENSAJE_ACTUALIZACION_DATOS_PERSONALES =
            the("Mensaje confirmacion actualizacion datos personales").
                    located(By.id("profile-message"));
    public static final Target BOTON_ACTUALIZAR_DATOS_PERSONALES =
            the("Boton actualizar datos personales").
                    locatedBy("(//form[@id='profile-update-form']//button)[1]");
    public static final Target BOTON_GUARDAR_ACTUALIZACION =
            the("Boton guardar actualizacion").
                    locatedBy("(//form[@id='profile-update-form']//button)[2]");
    public static final Target CAMPO_NOMBRES = the("Campo nombres actualizacion").
            located(By.name("first_name"));
    public static final Target CAMPO_APELLIDOS = the("Campo apellidos actualizacion").
            located(By.name("last_name"));
    public static final Target CAMPO_FECHA_NACIMIENTO = the("Campo de fecha cumpleanos").
            located(By.name("birth_date"));
    public static final Target CAMPO_CORREO = the("Campo correo").
            located(By.name("aux_email"));
    public static final Target CAMPO_GENERO = the("Campo genero").
            located(By.name("gender"));
    public static final Target OPCION_GENERO = the("Opcion Genero {0}").
            locatedBy("//option[@value='{0}']");
    public static final Target CAMPO_TELEFONO = the("Campo telefono").
            located(By.name("billing_phone"));


}
