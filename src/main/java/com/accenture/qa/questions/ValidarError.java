package com.accenture.qa.questions;

import com.accenture.qa.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ValidarError implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(LoginPage.MENSAJE_ERROR).answeredBy(actor);
    }

    public static ValidarError delLogin() {
        return new ValidarError();
    }
}
