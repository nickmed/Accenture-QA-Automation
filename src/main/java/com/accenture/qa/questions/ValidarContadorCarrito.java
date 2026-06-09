package com.accenture.qa.questions;

import com.accenture.qa.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidarContadorCarrito implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {

        return HomePage.ICONO_CARRITO.resolveFor(actor).getText();
    }

    public static ValidarContadorCarrito valor() {
        return new ValidarContadorCarrito();
    }
}
