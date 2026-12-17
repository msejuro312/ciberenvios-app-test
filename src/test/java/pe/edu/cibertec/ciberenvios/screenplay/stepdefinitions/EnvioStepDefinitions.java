package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.models.SolicitudEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnvioStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(@Transpose SolicitudEnvio solicitud) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conLosDatos(solicitud)
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstancia(String monto) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaPage.MONTO, isVisible())
                        .forNoMoreThan(15).seconds(),
                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.conElCodigoGuardado()
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ESTADO, isVisible())
                        .forNoMoreThan(15).seconds(),
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        String codigo = theActorInTheSpotlight()
                .recall(ClavesMemoria.CODIGO_ENVIO);

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.CODIGO, isVisible())
                        .forNoMoreThan(15).seconds(),
                Ensure.that(Detalle.codigo()).isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.BLOQUE_MAPA, isVisible())
                        .forNoMoreThan(15).seconds(),
                Ensure.that(DetallePage.BLOQUE_MAPA).isDisplayed()
        );
    }
}