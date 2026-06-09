package com.accenture.qa.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target CAMPO_USUARIO = Target.the("campo de usuario")
            .located(By.id("user-name"));

    public static final Target CAMPO_CONTRASENA = Target.the("campo de contraseña")
            .located(By.id("password"));

    public static final Target BOTON_LOGIN = Target.the("botón de login")
            .located(By.id("login-button"));

    public static final Target MENSAJE_ERROR = Target.the("mensaje de error")
            .located(By.cssSelector("[data-test='error']"));

}
