package com.accenture.qa.questions;

import com.accenture.qa.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ValidarTitulo implements Question<String> {


    public static Question<String> deLaPagina() {
        return new ValidarTitulo();
    }


    @Override
    public String answeredBy(Actor actor) {
        return Text.of(HomePage.TITULO_PRINCIPAL).answeredBy(actor);
    }
}
