package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Dashboard;
import pe.edu.cibertec.ciberenvios.screenplay.questions.MensajeDeError;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DashboardPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.con("ana", "Cibertec123"),
                WaitUntil.the(DashboardPage.SALUDO, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }

    @When("inicia sesión con el usuario {string} y la contraseña {string}")
    public void iniciaSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.con(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DashboardPage.SALUDO, isVisible())
                        .forNoMoreThan(15).seconds(),
                Ensure.that(Dashboard.saludo()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeError.visible()).isEqualTo(mensaje)
        );
    }

    @Then("debería seguir en la pantalla de inicio de sesión")
    public void deberiaSeguirEnLaPantallaDeInicioDeSesion() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginPage.BOTON_INGRESAR).isDisplayed()
        );
    }
}