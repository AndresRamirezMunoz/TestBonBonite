package co.com.test.bonbonite.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.targets.BaseTarget.the;

public class PaginaMiCuenta {

    public static final String MESANJE_BIENVENIDA = "Nos encanta tenerte aqu";

    public static final Target CAMPO_MENSAJE_BIENVENIDA_PERSONALIZADO =
            the("Campo mensaje bienvenida personalizado")
            .locatedBy("//div[@class='max-w-2xl ']");


    public static final Target CAMPO_USUARIO = the("Campo de usuario")
            .located(By.id("username"));
    public static final Target CAMPO_CONTRASENA = the("Campo de contraseña")
            .located(By.id("password"));
    public static final Target BOTON_LOGIN = the("Boton login")
            .located(By.name("login"));
    public static final Target OPCION_REGISTRO = the("Opcion de registro")
            .located(By.id("show_register"));
    public static final Target OPCION_LOGIN = the("Opcion de inicio de sesion")
            .located(By.id("show_login"));


    public static final Target CAMPO_CEDULA = the("Campo cedula")
            .located(By.id("reg_username"));
    public static final Target CAMPO_NOMBRE = the("Campo nombres")
            .located(By.id("first_name"));
    public static final Target CAMPO_APELLIDO = the("Campo apellidos")
            .located(By.id("last_name"));
    public static final Target CAMPO_CORREO = the("Campo correo")
            .located(By.id("reg_email"));
    public static final Target CAMPO_CONTRASENA1 = the("Campo contraseña")
            .located(By.id("reg_password"));
    public static final Target CAMPO_CONTRASENA2 = the("Campo confirmar contraseña")
            .located(By.id("reg_password2"));
    public static final Target CAMPO_MENSAJE_REGISTRO = the("Campo mensaje registro")
            .locatedBy("//div[@class='max-w-2xl ']/p[3]");


    public static final Target CHECK_AUTORIZACION = the("Check de autotizacion")
            .located(By.id("privacy_policy_reg"));
    public static final Target BOTON_REGISTRO = the("Boton registro")
            .located(By.name("register"));
    public static final Target CAMPO_CUENTA_REGISTRADA = the("Mensaje cuenta registrada")
            .locatedBy("//ul[@class='woocommerce-error']/li");


}
