package com.accenture.qa.ui;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target TITULO_PRINCIPAL = Target.the("título de la página principal")
            .locatedBy(".app_logo");

    public static final Target BOTON_AGREGAR_CARRITO = Target.the("Boton agregar al carrito")
            .locatedBy("#add-to-cart-sauce-labs-backpack");

    public static final Target ICONO_CARRITO = Target.the("Icono del carrito con el numero")
            .locatedBy(".shopping_cart_badge");
}

