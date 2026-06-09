package com.accenture.qa.stepdefinitions;

import com.accenture.qa.questions.ValidarContadorCarrito;
import com.accenture.qa.questions.ValidarError;
import com.accenture.qa.questions.ValidarTitulo;
import com.accenture.qa.tasks.AgregarProducto;
import com.accenture.qa.tasks.HacerLogin;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.hamcrest.Matchers;

public class LoginStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario abre la pagina de SauceDemo")
    public void queElUsuarioAbreLaPaginaDeSauceDemo() {
        OnStage.theActorCalled("Usuario").wasAbleTo(
                Open.url("https://www.saucedemo.com/")
        );
    }

    @Cuando("el ingresa sus credenciales {string} y {string}")
    public void elIngresaSusCredenciales(String usuario, String contrasena) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                HacerLogin.con(usuario, contrasena)
        );
    }

    @Entonces("el deberia ver el titulo {string} en la pagina principal")
    public void elDeberiaVerElTituloEnLaPaginaPrincipal(String tituloEsperado) {
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(ValidarTitulo.deLaPagina(), Matchers.equalTo(tituloEsperado))
        );
    }
    @Entonces("deberia ver un mensaje de error indicando que el usuario esta bloqueado")
    public void deberiaVerUnMensajeDeErrorIndicandoQueElUsuarioEstaBloqueado() {
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(ValidarError.delLogin(), org.hamcrest.Matchers.containsString("locked out"))
        );
    }
    @Cuando("el agrega un producto al carrito")
    public void elAgregaUnProductoAlCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarProducto.alCarrito()
        );
    }

    @Entonces("deberia ver que el carrito tiene {string} producto")
    public void deberiaVerQueElCarritoTieneProducto(String cantidadEsperada) {
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(ValidarContadorCarrito.valor(), org.hamcrest.Matchers.equalTo(cantidadEsperada))
        );
    }


}
