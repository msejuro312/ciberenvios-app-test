package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Anulacion;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.con(codigo)
        );
    }

    @When("anula el envío registrado")
    public void anulaElEnvioRegistrado() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.registrado()
        );
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.noPermitido()
        );
    }

    @Then("debería ver el error de anulación {string}")
    public void deberiaVerElErrorDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Anulacion.mensajeDeError()).isEqualTo(mensaje)
        );
    }

    @Then("el envío debería seguir en estado {string}")
    public void elEnvioDeberiaSeguirEnEstado(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }
}