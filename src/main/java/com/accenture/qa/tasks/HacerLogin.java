package com.accenture.qa.tasks;

import com.accenture.qa.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class HacerLogin implements Task {

    private final String usuario;
    private final String contrasena;

    public HacerLogin(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }


    public static HacerLogin con(String usuario, String contrasena) {
        return Tasks.instrumented(HacerLogin.class, usuario, contrasena);
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario).into(LoginPage.CAMPO_USUARIO),
                Enter.theValue(contrasena).into(LoginPage.CAMPO_CONTRASENA),
                Click.on(LoginPage.BOTON_LOGIN)
        );
    }
}
