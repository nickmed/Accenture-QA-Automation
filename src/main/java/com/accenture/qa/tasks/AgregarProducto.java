package com.accenture.qa.tasks;

import com.accenture.qa.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AgregarProducto implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        // Pausa breve para asegurar que los productos terminaron de cargar
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        actor.attemptsTo(
                WaitUntil.the(HomePage.BOTON_AGREGAR_CARRITO, isClickable()).forNoMoreThan(10).seconds(),
                // ¡AQUÍ ESTÁ LA MAGIA! Clic forzado por JavaScript
                JavaScriptClick.on(HomePage.BOTON_AGREGAR_CARRITO)
        );
    }

    public static AgregarProducto alCarrito() {
        return Tasks.instrumented(AgregarProducto.class);
    }
}


